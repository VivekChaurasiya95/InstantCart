package in.swiggy.android.feature.scratchCards.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.s0;
import in.swiggy.dls.componentkit.view.scratchView.ui.DlsCkScratchViewWithHeader;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f50114a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f50115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f50116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f50117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.scratchCards.model.c f50118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.imagecapture.k f50119g;

    public l(View view, boolean z, boolean z2, boolean z3, Ref$ObjectRef ref$ObjectRef, in.swiggy.android.feature.scratchCards.model.c cVar, androidx.camera.core.imagecapture.k kVar) {
        this.f50114a = view;
        this.b = z;
        this.f50115c = z2;
        this.f50116d = z3;
        this.f50117e = ref$ObjectRef;
        this.f50118f = cVar;
        this.f50119g = kVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        androidx.camera.core.imagecapture.k kVar = this.f50119g;
        in.swiggy.android.commonapp.databinding.h hVar = (in.swiggy.android.commonapp.databinding.h) kVar.f1365c;
        View view = this.f50114a;
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            return;
        }
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        DlsCkScratchViewWithHeader dlsCkScratchViewWithHeader = (DlsCkScratchViewWithHeader) view;
        if (this.b || this.f50115c || !this.f50116d) {
            return;
        }
        Ref$ObjectRef ref$ObjectRef = this.f50117e;
        in.swiggy.android.dls.tilt.c cVar = (in.swiggy.android.dls.tilt.c) ref$ObjectRef.f87429a;
        if (cVar != null) {
            cVar.b();
            return;
        }
        in.swiggy.android.feature.scratchCards.model.c cVar2 = this.f50118f;
        in.swiggy.android.dls.tilt.model.b bVar = new in.swiggy.android.dls.tilt.model.b(cVar2.b, cVar2.f50074c, null, null, cVar2.f50075d, cVar2.f50076e, cVar2.f50077f, new in.swiggy.android.dls.tilt.model.a(cVar2.f50078g, cVar2.f50079h, cVar2.f50080i, cVar2.f50081j, cVar2.f50082k));
        Context context = dlsCkScratchViewWithHeader.getContext();
        context.getClass();
        DlsCkScratchViewWithHeader dlsCkScratchViewWithHeader2 = hVar.H;
        dlsCkScratchViewWithHeader2.getClass();
        in.swiggy.android.dls.tilt.c cVar3 = new in.swiggy.android.dls.tilt.c(context, dlsCkScratchViewWithHeader2, bVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (cVar3.f45250e != null) {
            cVar3.b();
            hVar.H.setOnDrawCallback(new s0(14, ref$ObjectRef, kVar));
        }
        ref$ObjectRef.f87429a = cVar3;
    }
}
