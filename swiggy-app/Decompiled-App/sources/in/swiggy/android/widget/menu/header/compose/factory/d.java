package in.swiggy.android.widget.menu.header.compose.factory;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.widget.menu.header.compose.kit.f1;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.offer.model.b f75409a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f75410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuHeaderComposeViewModel$OfferTimerMode f75411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f75412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c0 f75413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f75414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LambdaSubscriber f75415h;

    public d(in.swiggy.android.tejas.feature.menu.offer.model.b bVar, String str, boolean z, MenuHeaderComposeViewModel$OfferTimerMode menuHeaderComposeViewModel$OfferTimerMode, long j2) {
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new f1("", ""));
        menuHeaderComposeViewModel$OfferTimerMode.getClass();
        this.f75409a = bVar;
        this.b = str;
        this.f75410c = z;
        this.f75411d = menuHeaderComposeViewModel$OfferTimerMode;
        this.f75412e = j2;
        this.f75413f = q0VarA;
        this.f75414g = false;
        this.f75415h = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f75409a, dVar.f75409a) && Intrinsics.e(this.b, dVar.b) && this.f75410c == dVar.f75410c && this.f75411d == dVar.f75411d && this.f75412e == dVar.f75412e && Intrinsics.e(this.f75413f, dVar.f75413f) && this.f75414g == dVar.f75414g && Intrinsics.e(this.f75415h, dVar.f75415h);
    }

    public final int hashCode() {
        int iC = w.c((this.f75413f.hashCode() + l.c((this.f75411d.hashCode() + w.c(w.b(this.f75409a.hashCode() * 31, 31, this.b), 31, this.f75410c)) * 31, 31, this.f75412e)) * 31, 31, this.f75414g);
        LambdaSubscriber lambdaSubscriber = this.f75415h;
        return iC + (lambdaSubscriber == null ? 0 : lambdaSubscriber.hashCode());
    }

    public final String toString() {
        return "OfferState(data=" + this.f75409a + ", callout=" + this.b + ", showDescription=" + this.f75410c + ", timerMode=" + this.f75411d + ", remainingSeconds=" + this.f75412e + ", details=" + this.f75413f + ", countdownEnded=" + this.f75414g + ", timerDisposable=" + this.f75415h + ")";
    }
}
