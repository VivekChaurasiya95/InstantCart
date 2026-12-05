package in.swiggy.dls.componentkit.view.scratchView.ui;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DlsCkScratchViewWithHeader f82326a;

    public b(DlsCkScratchViewWithHeader dlsCkScratchViewWithHeader) {
        this.f82326a = dlsCkScratchViewWithHeader;
    }

    @Override // in.swiggy.dls.componentkit.view.scratchView.ui.a
    public final void a() {
        DlsCkScratchViewWithHeader dlsCkScratchViewWithHeader = this.f82326a;
        dlsCkScratchViewWithHeader.w = true;
        a aVar = dlsCkScratchViewWithHeader.x;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // in.swiggy.dls.componentkit.view.scratchView.ui.a
    public final void b() {
        a aVar = this.f82326a.x;
        if (aVar != null) {
            aVar.b();
        }
    }
}
