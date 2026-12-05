package com.airbnb.lottie.network;

import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {
    @Override // com.airbnb.lottie.network.c
    public b a(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
        httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_GET);
        httpURLConnection.connect();
        return new in.swiggy.android.network.lottie.d(httpURLConnection);
    }
}
