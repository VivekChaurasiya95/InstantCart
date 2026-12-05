package in.swiggy.android.discovery.dynamicbottombar.mapper;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.deeplinks.processor.WebLinkProcessorV2;
import in.swiggy.android.mndutils.interfaces.t;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebLinkProcessorV2 f41821a;

    public g(WebLinkProcessorV2 webLinkProcessorV2) {
        this.f41821a = webLinkProcessorV2;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final boolean a(String str) {
        try {
            WebLinkProcessorV2 webLinkProcessorV2 = this.f41821a;
            Intent intent = new Intent();
            intent.setData(Uri.parse(str));
            return webLinkProcessorV2.matches(intent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Bundle b(String str) {
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        Bundle extras = this.f41821a.process(intent).getExtras();
        extras.getClass();
        return extras;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Function0 c(String str, t tVar) {
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        return new l(6, this, intent);
    }
}
