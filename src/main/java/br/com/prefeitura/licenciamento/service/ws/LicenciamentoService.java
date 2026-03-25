package br.com.prefeitura.licenciamento.service.ws;

import org.springframework.stereotype.Service;

import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class LicenciamentoService {

    private final JucespClient client;
    private final EmpresaLicenciamentoRepository repository;

    public LicenciamentoService(JucespClient client,
                                EmpresaLicenciamentoRepository repository) {
        this.client = client;
        this.repository = repository;
    }

    public void processar(LocalDate data) {

        System.out.println("🚀 Processando data: " + data);

        List<Long> protocolos = client.consultarProtocolosPorData(data);

        Date dateFiltro = Date.from(
                data.atStartOfDay(ZoneId.systemDefault()).toInstant()
        );

        for (Long id : protocolos) {

             Optional<ProtocoloLicenciamento> existente = repository.findById(id.intValue());

             ProtocoloLicenciamento licenciamento = client.consultarSolicitacao(id);

            if (existente.isEmpty()) {

                String razao = client.consultarDadosEmpresa(licenciamento.getNrProtocolo());

                licenciamento.setDsRazaoSocial(razao);
                licenciamento.setDtFiltro(dateFiltro);

                repository.save(licenciamento);

            } else {

                licenciamento.setDtFiltro(dateFiltro);

                repository.save(licenciamento);
            }
        }
    }
}
