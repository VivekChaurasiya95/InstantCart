package in.swiggy.android.mvvm.viewpager;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.base.a f58243a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f58244c;

    public a(b bVar, in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f58244c = bVar;
        this.f58243a = aVar;
        this.b = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f58244c.f58246d.a(this.b, this.f58243a);
    }
}
