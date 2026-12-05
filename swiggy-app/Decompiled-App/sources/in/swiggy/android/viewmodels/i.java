package in.swiggy.android.viewmodels;

import in.swiggy.android.apputils.d0;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68501a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f68502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f68503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f68504e;

    public /* synthetic */ i(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, int i2) {
        this.f68501a = i2;
        this.b = eVar;
        this.f68502c = eVar2;
        this.f68503d = eVar3;
        this.f68504e = eVar4;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f68501a;
        dagger.internal.e eVar = this.f68504e;
        dagger.internal.e eVar2 = this.f68503d;
        dagger.internal.e eVar3 = this.f68502c;
        dagger.internal.e eVar4 = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) obj;
                hVar.getClass();
                hVar.f68494g = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                hVar.f68495h = (in.swiggy.android.commonsui.utils.dls.j) eVar2.get();
                hVar.f68496i = (in.swiggy.android.commonsui.utils.dls.i) eVar.get();
                break;
            case 1:
                in.swiggy.android.widget.grid.meals.c cVar = (in.swiggy.android.widget.grid.meals.c) obj;
                cVar.f72386h = (d0) eVar4.get();
                cVar.f72387i = (in.swiggy.android.widget.item.meals.d) eVar3.get();
                cVar.f72388j = (dagger.b) eVar2.get();
                cVar.f72389k = (in.swiggy.android.cartkit.interfaces.a) eVar.get();
                break;
            case 2:
                in.swiggy.android.widget.stackedDiscovery.viewmodels.b bVar = (in.swiggy.android.widget.stackedDiscovery.viewmodels.b) obj;
                bVar.f78620h = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                bVar.f78621i = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                bVar.f78622j = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                bVar.f78623k = dagger.internal.b.a(eVar);
                break;
            case 3:
                in.swiggy.android.widget_item_floating_progress_button.b bVar2 = (in.swiggy.android.widget_item_floating_progress_button.b) obj;
                bVar2.getClass();
                bVar2.b = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            default:
                in.swiggy.android.widget_item_textbanner.d dVar = (in.swiggy.android.widget_item_textbanner.d) obj;
                dVar.f79407f = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                dVar.f79408g = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                dVar.f79409h = (in.swiggy.android.listingkit.interfaces.k) eVar2.get();
                dVar.f79410i = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
        }
    }
}
