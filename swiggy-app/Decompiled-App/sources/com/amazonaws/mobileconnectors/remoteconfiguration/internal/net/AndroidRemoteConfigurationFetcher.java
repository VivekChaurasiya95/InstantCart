package com.amazonaws.mobileconnectors.remoteconfiguration.internal.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import androidx.camera.camera2.internal.l;
import com.amazonaws.mobileconnectors.remoteconfiguration.Attributes;
import com.amazonaws.mobileconnectors.remoteconfiguration.exceptions.NetworkException;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.ConfigurationImpl;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfigurationImpl;
import com.google.gson.internal.c;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class AndroidRemoteConfigurationFetcher implements RemoteConfigurationFetcher {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f14860c = Pattern.compile("[1-9][0-9]*\\.[0-9]+\\.[0-9]+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14861a;
    public final URL b;

    public AndroidRemoteConfigurationFetcher(Context context, URL url) {
        if (context == null) {
            c.s("The context may not be null.");
            throw null;
        }
        if (url == null) {
            c.s("The endpoint may not be null.");
            throw null;
        }
        this.f14861a = context;
        this.b = url;
    }

    public JSONObject a(HttpURLConnection httpURLConnection) {
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                try {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                } catch (IOException unused) {
                }
                throw new NetworkException(l.i(responseCode, "Request unsuccessful. Received code "));
            }
            try {
                InputStream gZIPInputStream = "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(httpURLConnection.getInputStream()) : httpURLConnection.getInputStream();
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, StandardCharsets.UTF_8));
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                            try {
                                throw th;
                            } catch (Throwable th) {
                                if (gZIPInputStream != null) {
                                    try {
                                        gZIPInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        }
                        JSONObject jSONObject = new JSONObject(sb.toString());
                        bufferedReader.close();
                        if (gZIPInputStream != null) {
                            gZIPInputStream.close();
                        }
                        return jSONObject;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th5) {
                                th3.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            } catch (IOException e2) {
                throw new NetworkException("Error reading response.", e2);
            } catch (JSONException e3) {
                throw new NetworkException("Invalid response format.", e3);
            }
        } catch (IOException e4) {
            throw new NetworkException("Unable to get response code.", e4);
        }
    }

    public void b(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/x-amz-json-1.1");
        httpURLConnection.setRequestProperty("X-Amz-Target", "RemoteConfigurationDistributionService.QueryConfiguration");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        Matcher matcher = f14860c.matcher("");
        httpURLConnection.setRequestProperty(Constants.Network.USER_AGENT_HEADER, "Arcus-Android/" + (matcher.find() ? matcher.group() : "1.3.x"));
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.net.RemoteConfigurationFetcher
    public RemoteConfiguration fetch(String str, Attributes attributes, String str2, String str3) throws Throwable {
        NetworkInfo activeNetworkInfo;
        HttpURLConnection httpURLConnection = null;
        if (str == null) {
            c.s("The App Configuration ID may not be null");
            return null;
        }
        if (attributes == null) {
            c.s("The attributes may not be null");
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f14861a.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            throw new NetworkException("There is no network connectivity.");
        }
        TrafficStats.setThreadStatsTag(72283);
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) URLConnectionInstrumentation.openConnection(this.b.openConnection());
                try {
                    httpURLConnection2.setConnectTimeout(15000);
                    httpURLConnection2.setReadTimeout(15000);
                    httpURLConnection2.setUseCaches(false);
                    b(httpURLConnection2);
                    a(httpURLConnection2, a(str, attributes, str2, str3));
                    RemoteConfiguration remoteConfigurationA = a(str, a(httpURLConnection2));
                    httpURLConnection2.disconnect();
                    return remoteConfigurationA;
                } catch (IOException e2) {
                    e = e2;
                    httpURLConnection = httpURLConnection2;
                    throw new NetworkException("Unable to open connection", e);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void a(HttpURLConnection httpURLConnection, byte[] bArr) {
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                outputStream.flush();
                outputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        } catch (IOException e2) {
            throw new NetworkException("Error writing the request", e2);
        }
    }

    public byte[] a(String str, Attributes attributes, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appConfigId", str);
            jSONObject.put("lastSeenEntityTag", str2);
            jSONObject.put("localConfigurationInstanceId", str3);
            Map<String, Object> allAttributes = attributes.getAllAttributes();
            if (allAttributes != null) {
                jSONObject.put("clientAttributes", JSONObjectInstrumentation.toString(new JSONObject(allAttributes)));
            }
            return JSONObjectInstrumentation.toString(jSONObject).getBytes(StandardCharsets.UTF_8);
        } catch (JSONException e2) {
            throw new NetworkException("Error building request", e2);
        }
    }

    public RemoteConfiguration a(String str, JSONObject jSONObject) {
        ConfigurationImpl configurationImpl;
        try {
            boolean z = jSONObject.getBoolean("updatedConfigurationAvailable");
            String string = jSONObject.getString("entityTag");
            try {
                configurationImpl = new ConfigurationImpl(jSONObject.getString("resultVariables"), new Date());
            } catch (JSONException unused) {
                configurationImpl = null;
            }
            return new RemoteConfigurationImpl(configurationImpl, str, 2, string, z);
        } catch (JSONException e2) {
            throw new NetworkException("Expected elements missing from the response", e2);
        }
    }
}
