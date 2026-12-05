package in.swiggy.android.swiggylynx.databinding;

import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.grid.nativemxn.m;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.e;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public long A;
    public in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.c w;
    public final DlsTextView x;
    public final ImageView y;
    public final RecyclerView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        this.A = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.x = dlsTextView;
        dlsTextView.setTag(null);
        ImageView imageView = (ImageView) objArrX[2];
        this.y = imageView;
        imageView.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        this.z = recyclerView;
        recyclerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.c cVar) {
        this.w = cVar;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableArrayList observableArrayList;
        String str;
        Uri uri;
        m mVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.c cVar = this.w;
        long j3 = 7 & j2;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || cVar == null) {
                str = null;
                uri = null;
                mVar = null;
            } else {
                str = cVar.f65839c;
                uri = cVar.f65840d;
                mVar = cVar.f65842f;
            }
            observableArrayList = cVar != null ? cVar.f65841e : null;
            T(0, observableArrayList);
        } else {
            observableArrayList = null;
            str = null;
            uri = null;
            mVar = null;
        }
        long j4 = 4 & j2;
        HashMap map = j4 != 0 ? (HashMap) e.f65846a.getF87262a() : null;
        if ((j2 & 6) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
            ImageView imageView = this.y;
            imageView.getClass();
            if (uri != null) {
                imageView.setImageURI(uri);
            } else {
                imageView.setImageDrawable(null);
            }
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.z, mVar);
        }
        if (j3 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, observableArrayList);
        }
        if (j4 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.w0(this.z, map, 4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 4L;
        }
        C();
    }
}
