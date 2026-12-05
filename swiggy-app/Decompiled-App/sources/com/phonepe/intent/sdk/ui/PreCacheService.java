package com.phonepe.intent.sdk.ui;

import android.app.IntentService;
import android.content.Intent;
import android.text.TextUtils;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.util.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import jmjou.jmjou;
import krrvc.oohtx;
import krrvc.rcibs;
import org.json.JSONArray;
import org.json.JSONObject;
import qwsnv.chmha;
import qwsnv.cqqlq;
import qwsnv.jmbjl;
import qwsnv.qwsnv;
import qwsnv.wlgrx;
import rmqfk.hnxwl;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class PreCacheService extends IntentService {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou f25380irjuc;

    public class irjuc implements qwsnv {

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public final /* synthetic */ CountDownLatch f25381irjuc;

        public irjuc(CountDownLatch countDownLatch) {
            this.f25381irjuc = countDownLatch;
        }

        @Override // qwsnv.qwsnv
        public final void cqqlq(String str) {
            this.f25381irjuc.countDown();
        }

        @Override // qwsnv.qwsnv
        public final void irjuc(String str, int i2) {
            this.f25381irjuc.countDown();
        }
    }

    public PreCacheService() {
        super("PreCacheService");
        rcibs.jmjou("PreCacheService", "service is created");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        String strV;
        jmjou jmjouVar = (jmjou) intent.getParcelableExtra("data_factory");
        this.f25380irjuc = jmjouVar;
        if (jmjouVar == null) {
            return;
        }
        hnxwl hnxwlVar = (hnxwl) jmjouVar.irjuc(hnxwl.class);
        if (!hnxwlVar.f90951cqqlq.irjuc().getBoolean("isPrecacheEnabled", true)) {
            rcibs.irjuc("PreCacheService", "Precache has been disabled by config");
            return;
        }
        chmha chmhaVar = (chmha) this.f25380irjuc.irjuc(chmha.class);
        if (!oohtx.chmha(this.f25380irjuc)) {
            rcibs.cqqlq("PreCacheService", "service failed to set up http response cache. returning ..");
            return;
        }
        rcibs.chmha("PreCacheService", "fetching asset stats");
        if (hnxwlVar.f90951cqqlq.irjuc().getString("precacheUrl", null) == null || hnxwlVar.f90951cqqlq.irjuc().getString("precacheUrl", null).equals("")) {
            this.f25380irjuc.getClass();
            boolean zIrjuc = oohtx.irjuc((Boolean) jmjou.irjuc("com.phonepe.android.sdk.isUAT"));
            HashSet hashSet = wlgrx.f90911irjuc;
            strV = l.v(new StringBuilder(), wlgrx.chmha(zIrjuc).f90922irjuc, "/app/asset-stats");
        } else {
            strV = hnxwlVar.f90951cqqlq.irjuc().getString("precacheUrl", null);
        }
        jmjou jmjouVar2 = chmhaVar.f90877irjuc;
        jmjouVar2.getClass();
        HashMap map = new HashMap();
        jmjou.chmha chmhaVar2 = (jmjou.chmha) jmjouVar2.irjuc(jmjou.chmha.class);
        chmhaVar2.put(PaymentConstants.URL, strV);
        Boolean bool = Boolean.FALSE;
        chmhaVar2.put("isPost", bool);
        chmhaVar2.put("useCache", bool);
        chmhaVar2.put("defaultCache", bool);
        chmhaVar2.put("headers", map);
        chmhaVar2.put(Constants.SessionReplay.OFFLINE_KEY_BODY, null);
        chmha.irjuc irjucVarCqqlq = ((jmbjl) jmjouVar2.irjuc(jmbjl.class, chmhaVar2)).cqqlq();
        boolean z = irjucVarCqqlq.f90878chmha;
        String str = irjucVarCqqlq.f90879cqqlq;
        if (!z) {
            rcibs.cqqlq("PreCacheService", "pre caching attempt failed, returning. network request failed, network response = {" + str + "}.");
            return;
        }
        this.f25380irjuc.getClass();
        JSONObject jSONObjectChmha = jmjou.chmha(str);
        if (jSONObjectChmha == null || !jSONObjectChmha.has("assetUrlList")) {
            rcibs.cqqlq("PreCacheService", "either asset stats is null or does not have any asset url");
            return;
        }
        JSONArray jSONArray = (JSONArray) rmqfk.irjuc.get(jSONObjectChmha, "assetUrlList");
        if (jSONArray == null || jSONArray.length() == 0) {
            rcibs.cqqlq("PreCacheService", "either assetUrlList is null or empty");
            return;
        }
        int length = jSONArray.length();
        CountDownLatch countDownLatch = new CountDownLatch(length);
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = (String) rmqfk.irjuc.get(jSONArray, i2);
            if (TextUtils.isEmpty(str2)) {
                rcibs.cqqlq("PreCacheService", "asset url is null or empty");
                countDownLatch.countDown();
            } else {
                AsyncTaskInstrumentation.executeOnExecutor(new cqqlq(chmhaVar, str2, false, true, null, null, new irjuc(countDownLatch)), chmhaVar.f90876cqqlq, new Void[0]);
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            rcibs.irjuc("PreCacheService", l.q("thread got interrupted with message = {", e2.getMessage(), "} , letch count = {", Long.toString(countDownLatch.getCount()), "}"), e2);
        }
    }
}
