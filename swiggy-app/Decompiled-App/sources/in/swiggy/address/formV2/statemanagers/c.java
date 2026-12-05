package in.swiggy.address.formV2.statemanagers;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.z;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f27956a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p0 f27957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.flow.g f27958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f27959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f27960f;

    public c(e0 e0Var, e0 e0Var2, p0 p0Var, kotlinx.coroutines.flow.g gVar, p0 p0Var2, z zVar) {
        p0Var.getClass();
        gVar.getClass();
        p0Var2.getClass();
        this.f27956a = e0Var;
        this.b = e0Var2;
        this.f27957c = p0Var;
        this.f27958d = gVar;
        this.f27959e = p0Var2;
        this.f27960f = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return this.f27956a == cVar.f27956a && this.b == cVar.b && Intrinsics.e(this.f27957c, cVar.f27957c) && Intrinsics.e(this.f27958d, cVar.f27958d) && Intrinsics.e(this.f27959e, cVar.f27959e) && this.f27960f == cVar.f27960f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f27960f.hashCode() + ((this.f27959e.hashCode() + ((this.f27958d.hashCode() + ((this.f27957c.hashCode() + com.swiggy.gandalf.widgets.v2.h.e(this.b, this.f27956a.hashCode() * 31, 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DirectionsComponentState(textDirectionsState=" + this.f27956a + ", isTextDirectionsCollapsedState=" + this.b + ", voiceRecordingUIState=" + this.f27957c + ", voiceWaveformState=" + this.f27958d + ", recordingDurationState=" + this.f27959e + ", isValidState=" + this.f27960f + ")";
    }
}
