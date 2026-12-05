package in.swiggy.android.swiggylynx.plugin.dinersCart;

import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements f {

    @NotNull
    public static final c Companion = new c();
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f65256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dependencyconfig.g f65258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f65259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f65260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f65261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f65262i;

    public d(AppCompatActivity appCompatActivity, g gVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.dependencyconfig.g gVar2, i iVar, IFeatureFlags iFeatureFlags, b bVar3, a aVar) {
        gVar.getClass();
        iVar.getClass();
        iFeatureFlags.getClass();
        bVar3.getClass();
        aVar.getClass();
        this.b = appCompatActivity;
        this.f65256c = gVar;
        this.f65257d = bVar2;
        this.f65258e = gVar2;
        this.f65259f = iVar;
        this.f65260g = iFeatureFlags;
        this.f65261h = bVar3;
        this.f65262i = aVar;
    }

    public final void D(String str, com.swiggy.lynx.model.request.f fVar, String str2) {
        String strF;
        if (fVar == null || (strF = q.a(fVar.getClass()).f()) == null) {
            strF = "";
        }
        this.f65257d.a("diners_bridge_call", p0.i(new Pair("requestId", str), new Pair("payload_type", strF), new Pair(PaymentConstants.PAYLOAD, String.valueOf(fVar)), new Pair("diners_bridge_call", str2)));
    }

    public final void E(String str, com.swiggy.lynx.webinterface.a aVar, com.swiggy.lynx.model.request.f fVar, String str2, String str3, String str4) {
        String strF;
        if (fVar == null || (strF = q.a(fVar.getClass()).f()) == null) {
            strF = "";
        }
        this.f65257d.a("diners_web_cart_exception", p0.i(new Pair("requestId", str), new Pair("payload_type", strF), new Pair(PaymentConstants.PAYLOAD, String.valueOf(fVar)), new Pair("bridge_call_exception", str2), new Pair("failure_type", str3), new Pair("error_message", str4)));
        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
        aVar.a(str, 404, "Cart not found", aVar2, aVar2.serializer());
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        f.Companion.getClass();
        return a0.e(e.b, e.f65278c, e.f65279d, e.f65280e, e.f65281f, e.f65282g);
    }
}
