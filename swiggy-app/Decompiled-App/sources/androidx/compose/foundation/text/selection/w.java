package androidx.compose.foundation.text.selection;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.u1;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5226a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5230f;

    public /* synthetic */ w(AppCompatImageView appCompatImageView, int i2, DlsTextView dlsTextView, DoTextInfoV2 doTextInfoV2, int i3) {
        this.f5228d = appCompatImageView;
        this.b = i2;
        this.f5229e = dlsTextView;
        this.f5230f = doTextInfoV2;
        this.f5227c = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f5226a;
        int i3 = this.f5227c;
        int i4 = this.b;
        Object obj = this.f5230f;
        Object obj2 = this.f5229e;
        Object obj3 = this.f5228d;
        switch (i2) {
            case 0:
                androidx.collection.i iVar = (androidx.collection.i) obj3;
                u1 u1Var = (u1) obj2;
                int iIntValue = ((Number) ((Lazy) obj).getF87262a()).intValue();
                boolean z = u1Var.b;
                boolean z2 = u1Var.k() == CrossStatus.CROSSED;
                long j2 = ((androidx.compose.ui.text.x0) iVar.f2148e).j(i4);
                androidx.compose.ui.text.x0 x0Var = (androidx.compose.ui.text.x0) iVar.f2148e;
                androidx.compose.ui.text.x xVar = x0Var.b;
                int i5 = androidx.compose.ui.text.a1.f8308c;
                int iG = (int) (j2 >> 32);
                int iD = xVar.d(iG);
                int i6 = xVar.f8697f;
                if (iD != iIntValue) {
                    iG = iIntValue >= i6 ? x0Var.g(i6 - 1) : x0Var.g(iIntValue);
                }
                int iC = (int) (j2 & 4294967295L);
                if (xVar.d(iC) != iIntValue) {
                    iC = iIntValue >= i6 ? xVar.c(i6 - 1, false) : xVar.c(iIntValue, false);
                }
                if (iG == i3) {
                    return iVar.b(iC);
                }
                if (iC == i3) {
                    return iVar.b(iG);
                }
                if (!(z ^ z2) ? i4 >= iG : i4 > iC) {
                    iG = iC;
                }
                return iVar.b(iG);
            case 1:
                DlsTextView dlsTextView = (DlsTextView) obj2;
                DoTextInfoV2 doTextInfoV2 = (DoTextInfoV2) obj;
                int i7 = ((AppCompatImageView) obj3).getLayoutParams().width;
                Integer numValueOf = Integer.valueOf(i7);
                if (i7 <= 0) {
                    numValueOf = null;
                }
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.V(Math.max(numValueOf != null ? numValueOf.intValue() : i4, i4) + i3, dlsTextView, doTextInfoV2.f79601a);
                return Unit.f87273a;
            default:
                RoomDbEventMetadataTracker roomDbEventMetadataTracker = (RoomDbEventMetadataTracker) obj3;
                MetaStore metaStore = (MetaStore) obj;
                long jLongValue = ((Number) roomDbEventMetadataTracker.f85589d.invoke()).longValue();
                Iterator it = CollectionsKt.M((ArrayList) obj2, 500).iterator();
                while (it.hasNext()) {
                    metaStore.metaDao(roomDbEventMetadataTracker.b).b(this.b, this.f5227c, jLongValue, (List) it.next());
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ w(androidx.collection.i iVar, int i2, int i3, u1 u1Var, Lazy lazy) {
        this.f5228d = iVar;
        this.b = i2;
        this.f5227c = i3;
        this.f5229e = u1Var;
        this.f5230f = lazy;
    }

    public /* synthetic */ w(RoomDbEventMetadataTracker roomDbEventMetadataTracker, ArrayList arrayList, MetaStore metaStore, int i2, int i3) {
        this.f5228d = roomDbEventMetadataTracker;
        this.f5229e = arrayList;
        this.f5230f = metaStore;
        this.b = i2;
        this.f5227c = i3;
    }
}
