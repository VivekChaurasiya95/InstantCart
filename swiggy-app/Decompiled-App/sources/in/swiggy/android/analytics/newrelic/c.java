package in.swiggy.android.analytics.newrelic;

import in.swiggy.android.commonsui.utils.AssetType;
import kotlin.Result;
import kotlin.collections.u0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements in.swiggy.android.commonsui.utils.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f30082a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30086f;

    public c(b bVar, String str, String str2, String str3, String str4) {
        bVar.getClass();
        this.f30082a = bVar;
        this.b = str;
        this.f30083c = str2;
        this.f30084d = str3;
        this.f30085e = str4;
    }

    @Override // in.swiggy.android.commonsui.utils.f
    public final void a(AssetType assetType, String str, in.swiggy.android.menupage.fragment.g gVar) {
        Throwable th;
        String message;
        assetType.getClass();
        str.getClass();
        if (this.f30086f || assetType != AssetType.LOTTIE || !(gVar instanceof in.swiggy.android.commonsui.utils.c) || (th = ((in.swiggy.android.commonsui.utils.c) gVar).f32553d) == null || (message = th.getMessage()) == null) {
            return;
        }
        n nVarB = d.f30087a.b(message);
        if (Intrinsics.e(nVarB != null ? (String) ((u0) nVarB.a()).get(1) : null, "404")) {
            this.f30086f = true;
            try {
                kotlin.k kVar = Result.b;
                d.a(this.f30082a, this.b, str, this.f30083c, this.f30084d, this.f30085e);
            } catch (Throwable th2) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th2);
            }
        }
    }
}
