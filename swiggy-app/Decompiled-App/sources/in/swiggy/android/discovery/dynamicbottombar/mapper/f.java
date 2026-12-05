package in.swiggy.android.discovery.dynamicbottombar.mapper;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.moengage.pushbase.internal.q;
import in.swiggy.android.deeplinks.processor.DashWebLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DashWebLinkResolver;
import in.swiggy.android.mndutils.interfaces.t;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DashWebLinkProcessor f41820a;
    public final DashWebLinkResolver b;

    public f(DashWebLinkProcessor dashWebLinkProcessor, DashWebLinkResolver dashWebLinkResolver) {
        dashWebLinkProcessor.getClass();
        this.f41820a = dashWebLinkProcessor;
        this.b = dashWebLinkResolver;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final boolean a(String str) {
        try {
            return this.b.resolve(str);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Bundle b(String str) {
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        return this.f41820a.process(intent).getExtras();
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Function0 c(String str, t tVar) {
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        return new q(this.f41820a.process(intent), 2);
    }
}
