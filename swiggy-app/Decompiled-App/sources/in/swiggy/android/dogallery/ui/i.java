package in.swiggy.android.dogallery.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.github.chrisbanes.photoview.PhotoView;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.databinding.h1;
import in.swiggy.android.t;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.z0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f47124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f47125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f47126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f47127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f47128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f47129j;

    public i(Context context, List list, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.commonsui.utils.dls.g gVar, in.swiggy.android.fragments.actionButton.b bVar) {
        this.f47123d = 2;
        context.getClass();
        this.f47124e = context;
        this.f47125f = list;
        this.f47126g = aVar;
        this.f47127h = gVar;
        this.f47128i = bVar;
        this.f47129j = new in.swiggy.android.commonapp.navigator.d(19);
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        int i2 = this.f47123d;
        List list = this.f47125f;
        switch (i2) {
            case 0:
                if (list != null) {
                    return list.size();
                }
                return 0;
            case 1:
                if (list != null) {
                    return list.size();
                }
                return 0;
            default:
                return list.size();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        Media media;
        String ctaImage;
        int i3 = this.f47123d;
        Context context = this.f47124e;
        in.swiggy.android.commonsui.utils.dls.g gVar = this.f47127h;
        in.swiggy.android.commonsui.utils.dls.a aVar = this.f47126g;
        String str = "";
        List list = this.f47125f;
        switch (i3) {
            case 0:
                h hVar = (h) w1Var;
                ImageView imageView = hVar.u;
                if (list != null && (media = (Media) CollectionsKt.W(i2, list)) != null) {
                    String url = media.getUrl();
                    str = url != null ? url : "";
                    aVar.getClass();
                    gVar.getClass();
                    gVar.a(aVar.b(-1, context.getResources().getDisplayMetrics().widthPixels, str), imageView, (in.swiggy.android.commonapp.navigator.e) this.f47129j);
                    if (((d) this.f47128i) != null) {
                        imageView.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(7, this, hVar));
                    }
                    break;
                }
                break;
            case 1:
                k kVar = (k) w1Var;
                PhotoView photoView = kVar.u;
                ExoPlayerCustomVideoView exoPlayerCustomVideoView = kVar.v;
                Media media2 = list != null ? (Media) list.get(i2) : null;
                if (!Intrinsics.e(media2 != null ? media2.getType() : null, "IMAGE")) {
                    photoView.setVisibility(8);
                    exoPlayerCustomVideoView.setVisibility(0);
                    if (media2 != null) {
                        this.f47128i = kVar;
                        String url2 = media2.getUrl();
                        Media placeholder = media2.getPlaceholder();
                        exoPlayerCustomVideoView.bindViewModel(new ExoPlayerCustomVideoModel(url2, placeholder != null ? placeholder.getUrl() : null, false, false, false, false, 0L, false, 1.0f, null, false, false, true, false, 0, BusinessLine.Dineout, 28412, null));
                    }
                } else {
                    exoPlayerCustomVideoView.setVisibility(8);
                    photoView.setVisibility(0);
                    String url3 = media2.getUrl();
                    str = url3 != null ? url3 : "";
                    aVar.getClass();
                    gVar.getClass();
                    String strB = aVar.b(-1, context.getResources().getDisplayMetrics().widthPixels, str);
                    androidx.compose.foundation.lazy.staggeredgrid.j jVar = new androidx.compose.foundation.lazy.staggeredgrid.j();
                    jVar.b = kVar;
                    jVar.f4173a = i2;
                    jVar.f4174c = this;
                    gVar.a(strB, photoView, jVar);
                }
                break;
            default:
                in.swiggy.android.fragments.actionButton.a aVar2 = (in.swiggy.android.fragments.actionButton.a) w1Var;
                CTA cta = (CTA) list.get(i2);
                h1 h1Var = aVar2.u;
                if (cta != null) {
                    i iVar = aVar2.v;
                    h1Var.y.setText(cta.getText());
                    CtaMetaInfo meta = cta.getMeta();
                    if (meta != null && (ctaImage = meta.getCtaImage()) != null) {
                        str = ctaImage;
                    }
                    in.swiggy.android.commonsui.utils.dls.a aVar3 = iVar.f47126g;
                    in.swiggy.android.commonsui.utils.dls.g gVar2 = iVar.f47127h;
                    aVar3.getClass();
                    gVar2.getClass();
                    String strB2 = aVar3.b(-1, iVar.f47124e.getResources().getDisplayMetrics().widthPixels, str);
                    AppCompatImageView appCompatImageView = h1Var.w;
                    appCompatImageView.getClass();
                    gVar2.a(strB2, appCompatImageView, (in.swiggy.android.commonapp.navigator.d) iVar.f47129j);
                    h1Var.f10142e.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(10, iVar, cta));
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        int i3 = this.f47123d;
        Context context = this.f47124e;
        switch (i3) {
            case 0:
                View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.android.dogallery.f.item_dineout_menu_image, viewGroup, false);
                viewInflate.getClass();
                return new h(viewInflate);
            case 1:
                View viewInflate2 = LayoutInflater.from(context).inflate(in.swiggy.android.dogallery.f.item_dineout_menu_image_pager, viewGroup, false);
                viewInflate2.getClass();
                return new k(viewInflate2);
            default:
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i4 = h1.z;
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                h1 h1Var = (h1) z.s(layoutInflaterFrom, t.item_phone_number, viewGroup, false, null);
                h1Var.getClass();
                return new in.swiggy.android.fragments.actionButton.a(this, h1Var);
        }
    }

    public void w(Map map) {
        map.getClass();
        Map map2 = (Map) this.f47129j;
        this.f47129j = map;
        LinkedHashSet linkedHashSetI = z0.i(map2.keySet(), map.keySet());
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetI) {
            int iIntValue = ((Number) obj).intValue();
            if (!Intrinsics.e(map2.get(Integer.valueOf(iIntValue)), map.get(Integer.valueOf(iIntValue)))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i(((Number) it.next()).intValue());
        }
    }

    public i(Context context, ArrayList arrayList, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.commonsui.utils.dls.g gVar, d dVar) {
        this.f47123d = 0;
        this.f47124e = context;
        this.f47125f = arrayList;
        this.f47126g = aVar;
        this.f47127h = gVar;
        this.f47128i = dVar;
        this.f47129j = new in.swiggy.android.commonapp.navigator.e(10);
    }

    public i(Context context, ArrayList arrayList, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.commonsui.utils.dls.g gVar) {
        this.f47123d = 1;
        this.f47124e = context;
        this.f47125f = arrayList;
        this.f47126g = aVar;
        this.f47127h = gVar;
        this.f47129j = p0.c();
    }
}
