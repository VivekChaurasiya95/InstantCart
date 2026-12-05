package in.swiggy.dls.componentkit.rdpmasthead.ui;

import android.graphics.Bitmap;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.target.i;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.dls.componentkit.databinding.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.rdpmasthead.datamodels.c f81646a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f81647c;

    public a(in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar, b bVar, c cVar2) {
        this.f81646a = cVar;
        this.b = bVar;
        this.f81647c = cVar2;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean i(GlideException glideException, Object obj, i iVar, boolean z) {
        String strR = g.r(glideException);
        kotlin.jvm.functions.c cVar = this.f81646a.f81628e;
        if (cVar == null) {
            return false;
        }
        cVar.invoke(Integer.valueOf(this.b.p()), strR, Boolean.FALSE);
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean k(Object obj, Object obj2, i iVar, DataSource dataSource, boolean z) {
        Bitmap bitmap = (Bitmap) obj;
        obj2.getClass();
        iVar.getClass();
        dataSource.getClass();
        b bVar = this.b;
        l lVar = bVar.u;
        lVar.w.setImageBitmap(bitmap);
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar = this.f81646a;
        kotlin.jvm.functions.c cVar2 = cVar.f81628e;
        if (cVar2 != null) {
            cVar2.invoke(Integer.valueOf(bVar.p()), null, Boolean.TRUE);
        }
        if (this.f81647c.f81650f > 1) {
            n.w(n.a(o0.f88175a), null, null, new RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1(lVar.x.getContext(), bVar.v.f81651g ? 0.27f : 0.45f, bitmap, bVar, cVar, null), 3);
        }
        return true;
    }
}
