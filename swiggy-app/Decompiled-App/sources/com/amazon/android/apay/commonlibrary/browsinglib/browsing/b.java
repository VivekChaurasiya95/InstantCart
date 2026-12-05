package com.amazon.android.apay.commonlibrary.browsinglib.browsing;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.e;
import com.amazon.android.apay.commonlibrary.browsinglib.model.BrowsingRequest;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayError;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.widget.multisizemxn.item.n;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14617a;

    public b(Context context) {
        this.f14617a = context;
    }

    public static e b(BrowsingRequest browsingRequest) {
        e1 e1Var;
        try {
            e1Var = new e1(Integer.valueOf(Color.parseColor(browsingRequest.getCustomTabToolbarColor()) | (-16777216)));
        } catch (Exception unused) {
            e1Var = new e1(Integer.valueOf((-16777216) | Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR)));
        }
        d dVar = new d(0);
        ((Intent) dVar.f896c).putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
        Bundle bundle = new Bundle();
        Integer num = (Integer) e1Var.f57568a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        dVar.f899f = bundle;
        e eVarH = dVar.h();
        Intent intent = eVarH.f900a;
        intent.setPackage("com.android.chrome");
        intent.putExtra("com.android.browser.headers", n.c(browsingRequest));
        return eVarH;
    }

    @Override // com.amazon.android.apay.commonlibrary.browsinglib.browsing.a
    public final void a(BrowsingRequest browsingRequest) {
        InstrumentUtil.addMetricEvent("CustomTabInvoked", "BrowsingExperience", browsingRequest.getStitchingId());
        try {
            e eVarB = b(browsingRequest);
            Context context = this.f14617a;
            Uri uri = Uri.parse(browsingRequest.getPayUrl());
            Intent intent = eVarB.f900a;
            intent.setData(uri);
            context.startActivity(intent, eVarB.b);
        } catch (Exception unused) {
            InstrumentUtil.addMetricEvent("CustomTabInvokedError", "BrowsingExperience", browsingRequest.getStitchingId());
            throw new AmazonPayError(MerchantConstants.BROWSING_EXPERIENCE_ERROR, "Unable to launch url on custom tabs");
        } catch (NoSuchMethodError unused2) {
            InstrumentUtil.addMetricEvent("CustomTabInvokedIncompatible", "BrowsingExperience", browsingRequest.getStitchingId());
            throw new AmazonPayError(MerchantConstants.BROWSING_EXPERIENCE_ERROR, "The current version of chrome custom tabs being used by your application is not compatible with the sdk. Please use version 25+.");
        }
    }
}
