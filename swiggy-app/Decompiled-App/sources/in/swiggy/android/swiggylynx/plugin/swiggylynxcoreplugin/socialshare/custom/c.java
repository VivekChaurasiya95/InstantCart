package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom;

import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f65838a;
    public final in.swiggy.android.dls.titleBar.delegate.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f65840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableArrayList f65841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.nativemxn.m f65842f;

    public c(List list, in.swiggy.android.dls.titleBar.delegate.f fVar, String str, Uri uri) {
        list.getClass();
        this.f65838a = list;
        this.b = fVar;
        this.f65839c = str;
        this.f65840d = uri;
        this.f65841e = new ObservableArrayList();
        this.f65842f = new in.swiggy.android.mxn.grid.nativemxn.m(this, 2);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        for (h hVar : this.f65838a) {
            if (hVar.b() != null) {
                this.f65841e.add(new d(hVar));
            }
        }
    }
}
