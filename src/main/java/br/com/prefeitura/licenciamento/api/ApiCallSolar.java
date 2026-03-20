package br.com.prefeitura.licenciamento.api;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.cert.X509Certificate;
import java.util.Map;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import com.fasterxml.jackson.databind.ObjectMapper;





public class ApiCallSolar {
	private String AUTH_TOKEN = "";
	String apiUrl = null;
		
    
    public ApiCallSolar(String apiUrl, String chave) {
        this.apiUrl = apiUrl;
        this.AUTH_TOKEN = chave;
    }
    
    public ApiCallSolar(String apiUrl) {
        this.apiUrl = apiUrl;
        this.AUTH_TOKEN = AccessTokenFetcher.getAccessToken();
    }
    
    protected void disable() {
        try {
            TrustManager[] trustAllCerts = new TrustManager[]{
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() {
                        return null;
                    }
    
                    public void checkClientTrusted(X509Certificate[] certs, String authType) {
                    }
    
                    public void checkServerTrusted(X509Certificate[] certs, String authType) {
                    }
                }
            };
    
            SSLContext sc = SSLContext.getInstance("TLS");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	private HttpURLConnection conectar(String request) throws IOException {
    URL url = new URL(apiUrl);
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    
    // Configurações de Resiliência
    connection.setConnectTimeout(15000); 
    connection.setReadTimeout(60000);
    
    connection.setRequestMethod(request);
    connection.setRequestProperty("Authorization", "Bearer " + AUTH_TOKEN);
    connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
    connection.setRequestProperty("Accept", "application/json");
    
    // Melhora a compatibilidade com o pool de conexões
    connection.setRequestProperty("Connection", "close"); 

    if (!request.equalsIgnoreCase("GET")) {
        connection.setDoOutput(true);
    }

    return connection;
}

   /*  private HttpURLConnection conectar(String request) throws IOException {
        URL url = new URL(apiUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        
        connection.setRequestMethod(request);
        connection.setRequestProperty("Authorization", "Bearer " + AUTH_TOKEN);
        //connection.setRequestProperty("Content-Type", "application/json");
		connection.setRequestProperty("Content-Type", "application/json; utf-8");
		connection.setRequestProperty("Accept", "application/json");
		

        // Apenas define saída para POST, PUT e DELETE
        if (!request.equals("GET")) {
            connection.setDoOutput(true);
        }

        return connection;
    }*/
    
    protected StringBuilder executar(Map<String, Object> params) {
        return executar(params, "POST");
    }

    protected StringBuilder executar(Map<String, Object> params, String tipo) {
        if ("GET".equals(tipo)) {
            return executarGet(params);
        }
        return executarPostPutDelete(params, tipo);
    }

    private StringBuilder executarPostPutDelete(Map<String, Object> params, String tipo) {
        try {
            HttpURLConnection connection = conectar(tipo);

            
            String requestBody = new ObjectMapper().writeValueAsString(params);
            System.out.println("Executando: " + requestBody);
            try (OutputStream outputStream = connection.getOutputStream()) {
                outputStream.write(requestBody.getBytes("utf-8"));
			   //byte[] input = jsonBody.getBytes("utf-8");
    			//outputStream.write(input, 0, input.length);
            }

            return obterResposta(connection);

        } catch (IOException e) {
            e.printStackTrace();
            return new StringBuilder(e.getMessage());
        }
    }

    private StringBuilder executarGet(Map<String, Object> params) {
        try {
            // Adicionando parâmetros na URL para GET
            String queryString = params.entrySet()
                .stream()
                .map(entry -> entry.getKey() + "=" + entry.getValue())
                .reduce((a, b) -> a + "&" + b)
                .orElse("");

            URL url = new URL(apiUrl + "?" + queryString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.setRequestProperty("Authorization", "Bearer " + AUTH_TOKEN);
            connection.setRequestProperty("Content-Type", "application/json");

            return obterResposta(connection);

        } catch (IOException e) {
            e.printStackTrace();
            return new StringBuilder(e.getMessage());
        }
    }

    private StringBuilder obterResposta(HttpURLConnection connection) throws IOException {
        int responseCode = connection.getResponseCode();
        @SuppressWarnings("resource")
		BufferedReader reader = (responseCode == HttpURLConnection.HTTP_OK)
                ? new BufferedReader(new InputStreamReader(connection.getInputStream()))
                : new BufferedReader(new InputStreamReader(connection.getErrorStream()));

        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        return response;
    }
}
	
	/*
	private String AUTH_TOKEN = "";

	String apiUrl = "https://eprocesso.diadema.sp.gov.br:443/solarbpm-integracao/processo/buscar-dados-processo-resumo";
	
	//"POST", "PUT"
	
	public ApiCallSolar(String apiUrl, String chave) {
		this.apiUrl = apiUrl;
		this.AUTH_TOKEN = chave;
	
	}
	
	public ApiCallSolar(String apiUrl) {
		this.apiUrl = apiUrl;
		this.AUTH_TOKEN = AccessTokenFetcher.getAccessToken();
	
	}
	
	 protected void disable() {
	        try {
	            TrustManager[] trustAllCerts = new TrustManager[]{
	                new X509TrustManager() {
	                    public X509Certificate[] getAcceptedIssuers() {
	                        return null;
	                    }
	    
	                    public void checkClientTrusted(X509Certificate[] certs, String authType) {
	                    }
	    
	                    public void checkServerTrusted(X509Certificate[] certs, String authType) {
	                    }
	                }
	            };
	    
	            SSLContext sc = SSLContext.getInstance("TLS");
	            sc.init(null, trustAllCerts, new java.security.SecureRandom());
	            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	
	private HttpURLConnection conectar(String request) throws IOException {
		//if(AUTH_TOKEN == null || AUTH_TOKEN.equals("")){
		//	AUTH_TOKEN = AccessTokenFetcher.getAccessToken(); //"d96c2004-0d3f-48ba-b46f-31af9adba88c" ;//;
		//}
		
		
		URL url = new URL(apiUrl);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();

		// Configuração do método de requisição
		connection.setRequestMethod(request);

		// Configuração do token de autenticação
		connection.setRequestProperty("Authorization", "Bearer " + AUTH_TOKEN);
		
		connection.setRequestProperty("Content-Type", "application/json");

		// Habilita a entrada e saída de dados
		connection.setDoOutput(true);
		
		return connection;
	} 
	
	
	protected StringBuilder executar(Map<String, Object> params, String tipo) {

		int responseCode = 0;
		
		
		
		//aqui o sistema terar que realizar uma nova tentativa		
		
		 try {
			 HttpURLConnection connection = conectar(tipo);
			// Conversão dos parâmetros para JSON usando Jackson
			String requestBody = new ObjectMapper().writeValueAsString(params);
			//System.out.println(requestBody);
			
			// Envio do corpo da requisição
			try (OutputStream outputStream = connection.getOutputStream()) {
				outputStream.write(requestBody.getBytes());
			}

			// Conversão dos parâmetros para JSON
			// String requestBody = new Gson().toJson(params);

			// Envio do corpo da requisição
			try (OutputStream outputStream = connection.getOutputStream()) {
				outputStream.write(requestBody.getBytes());
			}

			// Obtém a resposta da API
			 responseCode = connection.getResponseCode();
			BufferedReader reader;

			if (responseCode == HttpURLConnection.HTTP_OK) {
				reader = new BufferedReader(new InputStreamReader(
						connection.getInputStream()));
			} else {
				
				reader = new BufferedReader(new InputStreamReader(
						connection.getErrorStream()));
			}
			System.out.println(requestBody);
		 

			// Leitura da resposta
			String line;
			StringBuilder response = new StringBuilder();
			while ((line = reader.readLine()) != null) {
				response.append(line);
			}
			
			
			
			return response;
			
		} catch (IOException e) {

			e.printStackTrace();
			StringBuilder es = new StringBuilder();
			es.append(e.getMessage());
			return es ;
		}
		
		 //return null;
		 
	}
	
	

	
	
	protected StringBuilder executar(Map<String, Object> params) {
		return executar(params, "POST");

	}
}
*/