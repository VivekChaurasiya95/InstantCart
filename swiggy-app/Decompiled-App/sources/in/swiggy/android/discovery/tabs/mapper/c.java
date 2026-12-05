package in.swiggy.android.discovery.tabs.mapper;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.deeplinks.processor.DashWebLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DashWebLinkResolver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.discovery.tabs.mapper.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DashWebLinkProcessor f42619a;
    public final DashWebLinkResolver b;

    public c(DashWebLinkProcessor dashWebLinkProcessor, DashWebLinkResolver dashWebLinkResolver) {
        dashWebLinkProcessor.getClass();
        this.f42619a = dashWebLinkProcessor;
        this.b = dashWebLinkResolver;
    }

    @Override // in.swiggy.android.discovery.tabs.mapper.interfaces.a
    public final boolean a(String str) {
        try {
            return this.b.resolve(str);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // in.swiggy.android.discovery.tabs.mapper.interfaces.a
    public final Bundle b(String str) {
        str.getClass();
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        Intent intentProcess = this.f42619a.process(intent);
        intentProcess.putExtra("hideBackButton", false);
        return intentProcess.getExtras();
    }

    @Override // in.swiggy.android.discovery.tabs.mapper.interfaces.a
    public final Function0 c(String str) {
        str.getClass();
        return new l(17, this, str);
    }
}
