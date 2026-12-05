package in.swiggy.android.dogallery.ui.gallery;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dogallery.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f47111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f47112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f47113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f47114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f47115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dogallery.ui.gallery.tab.a f47116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f47117j;

    public c(List list, BusinessLine businessLine, h hVar, k kVar, int i2, in.swiggy.android.dogallery.ui.gallery.tab.a aVar) {
        list.getClass();
        businessLine.getClass();
        hVar.getClass();
        this.f47111d = list;
        this.f47112e = businessLine;
        this.f47113f = hVar;
        this.f47114g = kVar;
        this.f47115h = i2;
        this.f47116i = aVar;
        this.f47117j = -1;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f47111d.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, final int i2) {
        String url;
        b bVar = (b) w1Var;
        Media media = (Media) this.f47111d.get(i2);
        media.getClass();
        int i3 = bVar.u.f10142e.getContext().getResources().getDisplayMetrics().widthPixels;
        Context context = bVar.u.f10142e.getContext();
        context.getClass();
        boolean zE = com.facebook.appevents.c.E(context);
        if (i3 > 0) {
            i3 /= 2;
            if (com.facebook.appevents.c.f15950a && zE) {
                i3 /= 2;
            }
        }
        final int i4 = 0;
        bVar.u.x.setVisibility(Intrinsics.e(media.getType(), "VIDEO") ? 0 : 8);
        final c cVar = bVar.v;
        final in.swiggy.android.dogallery.ui.gallery.tab.a aVar = cVar.f47116i;
        if (aVar != null) {
            bVar.u.w.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.dogallery.ui.gallery.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i4;
                    c cVar2 = cVar;
                    int i6 = i2;
                    kotlin.jvm.functions.c cVar3 = aVar;
                    switch (i5) {
                        case 0:
                            Integer numValueOf = Integer.valueOf(i6);
                            List list = cVar2.f47111d;
                            cVar3.invoke(numValueOf, list, ((Media) list.get(i6)).getType());
                            break;
                        default:
                            Integer numValueOf2 = Integer.valueOf(i6);
                            List list2 = cVar2.f47111d;
                            cVar3.invoke(numValueOf2, list2, ((Media) list2.get(i6)).getType());
                            break;
                    }
                }
            });
        }
        HashMap mapE = p0.e(new Pair("id", media.getId()));
        String strA = null;
        if (Intrinsics.e(media.getType(), "IMAGE")) {
            String url2 = media.getUrl();
            if (url2 != null) {
                if (StringsKt.T(url2)) {
                    url2 = null;
                }
                if (url2 != null) {
                    strA = bVar.v.f47113f.a(url2, -1, i3, mapE);
                }
            }
        } else {
            final c cVar2 = bVar.v;
            final in.swiggy.android.dogallery.ui.gallery.tab.a aVar2 = cVar2.f47116i;
            if (aVar2 != null) {
                final int i5 = 1;
                bVar.u.x.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.dogallery.ui.gallery.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i6 = i5;
                        c cVar3 = cVar2;
                        int i7 = i2;
                        kotlin.jvm.functions.c cVar4 = aVar2;
                        switch (i6) {
                            case 0:
                                Integer numValueOf = Integer.valueOf(i7);
                                List list = cVar3.f47111d;
                                cVar4.invoke(numValueOf, list, ((Media) list.get(i7)).getType());
                                break;
                            default:
                                Integer numValueOf2 = Integer.valueOf(i7);
                                List list2 = cVar3.f47111d;
                                cVar4.invoke(numValueOf2, list2, ((Media) list2.get(i7)).getType());
                                break;
                        }
                    }
                });
            }
            Media placeholder = media.getPlaceholder();
            if (placeholder != null && (url = placeholder.getUrl()) != null) {
                if (StringsKt.T(url)) {
                    url = null;
                }
                if (url != null) {
                    strA = bVar.v.f47113f.a(url, -1, i3, mapE);
                }
            }
        }
        if (strA != null) {
            c cVar3 = bVar.v;
            bVar.u.Z(new d(strA, cVar3.f47114g, cVar3.f47112e, i3));
        }
        bVar.u.j();
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        in.swiggy.android.dogallery.databinding.d dVar = (in.swiggy.android.dogallery.databinding.d) androidx.databinding.h.d(LayoutInflater.from(viewGroup.getContext()), f.dineout_gallery_image_item, viewGroup, false, null);
        dVar.getClass();
        return new b(this, dVar);
    }
}
