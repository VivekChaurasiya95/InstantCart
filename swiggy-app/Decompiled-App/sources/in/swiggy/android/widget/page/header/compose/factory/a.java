package in.swiggy.android.widget.page.header.compose.factory;

import com.bumptech.glide.d;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.widget.compose.kit.o;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f76020a;

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    public a(in.swiggy.android.tejas.feature.listing.pageheader.model.a aVar, c cVar) {
        String str;
        cVar.getClass();
        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
        int i2 = (int) (iD * 1.0f);
        String imageId = aVar.getData().getImageId();
        if (imageId != null) {
            str = !StringsKt.T(imageId) ? imageId : null;
            str = str == null ? "page_header" : str;
        }
        this.f76020a = i.d(i.a(new in.swiggy.android.widget.page.header.compose.a(str, c.l(cVar, i2, iD, imageId, null, 56), d.Q())));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f76020a;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
    }
}
