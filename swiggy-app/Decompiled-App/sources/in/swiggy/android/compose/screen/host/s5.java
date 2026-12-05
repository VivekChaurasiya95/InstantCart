package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.contextualtriggerkit.models.a f35554a;
    public final LandingCollectionContextualTriggerPresentation b;

    public s5(in.swiggy.android.contextualtriggerkit.models.a aVar, LandingCollectionContextualTriggerPresentation landingCollectionContextualTriggerPresentation) {
        landingCollectionContextualTriggerPresentation.getClass();
        this.f35554a = aVar;
        this.b = landingCollectionContextualTriggerPresentation;
    }

    public static s5 a(s5 s5Var, LandingCollectionContextualTriggerPresentation landingCollectionContextualTriggerPresentation) {
        in.swiggy.android.contextualtriggerkit.models.a aVar = s5Var.f35554a;
        landingCollectionContextualTriggerPresentation.getClass();
        return new s5(aVar, landingCollectionContextualTriggerPresentation);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s5)) {
            return false;
        }
        s5 s5Var = (s5) obj;
        return Intrinsics.e(this.f35554a, s5Var.f35554a) && this.b == s5Var.b;
    }

    public final int hashCode() {
        in.swiggy.android.contextualtriggerkit.models.a aVar = this.f35554a;
        return this.b.hashCode() + ((aVar == null ? 0 : aVar.hashCode()) * 31);
    }

    public final String toString() {
        return "LandingCollectionContextualTriggerUiState(data=" + this.f35554a + ", presentation=" + this.b + ")";
    }

    public /* synthetic */ s5() {
        this(null, LandingCollectionContextualTriggerPresentation.Hidden);
    }
}
