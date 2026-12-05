package in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.h;
import in.swiggy.dls.common_component_kit.model.t;
import in.swiggy.dls.common_component_kit.model.u;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f80271a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f80272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f80273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f80274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f80275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f80276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dinersone.ui.scenes.a f80277h;

    public d(h hVar, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, t tVar, u uVar, List list, a aVar, in.swiggy.android.dinersone.ui.scenes.a aVar2) {
        list.getClass();
        this.f80271a = hVar;
        this.b = doTextInfoV2;
        this.f80272c = doTextInfoV3;
        this.f80273d = tVar;
        this.f80274e = uVar;
        this.f80275f = list;
        this.f80276g = aVar;
        this.f80277h = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f80271a.equals(dVar.f80271a) && this.b.equals(dVar.b) && this.f80272c.equals(dVar.f80272c) && Intrinsics.e(this.f80273d, dVar.f80273d) && this.f80274e.equals(dVar.f80274e) && Intrinsics.e(this.f80275f, dVar.f80275f) && this.f80276g.equals(dVar.f80276g) && this.f80277h == dVar.f80277h;
        }
        return false;
    }

    public final int hashCode() {
        int iA = n0.a(this.f80272c, n0.a(this.b, this.f80271a.hashCode() * 31, 31), 31);
        t tVar = this.f80273d;
        return this.f80277h.hashCode() + ((this.f80276g.hashCode() + l.d((this.f80274e.hashCode() + ((iA + (tVar == null ? 0 : tVar.hashCode())) * 31)) * 31, 31, this.f80275f)) * 31);
    }

    public final String toString() {
        return "PayModalOfferItemInfoDataModel(logoCtx=" + this.f80271a + ", text=" + this.b + ", subText=" + this.f80272c + ", timer=" + this.f80273d + ", expiredTooltip=" + this.f80274e + ", offerIds=" + this.f80275f + ", header=" + this.f80276g + ", sendExpiredOfferImpression=" + this.f80277h + ")";
    }
}
