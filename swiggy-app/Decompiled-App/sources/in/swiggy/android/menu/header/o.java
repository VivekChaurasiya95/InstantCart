package in.swiggy.android.menu.header;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextDecoration;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.feature.menu.header.model.TokenType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.header.model.a f55946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f55947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f55948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f55949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f55950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f55951i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f55952j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f55953k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f55954l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f55955m;
    public final ObservableField n;
    public final ObservableInt o;
    public final ObservableBoolean p;
    public final ObservableBoolean q;
    public final ObservableBoolean r;
    public final ArrayList s;

    public o(in.swiggy.android.tejas.feature.menu.header.model.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, Map map, String str) {
        map.getClass();
        str.getClass();
        this.f55946d = aVar;
        this.f55947e = aVar2;
        this.f55948f = map;
        this.f55949g = str;
        this.f55954l = new LinkedHashMap();
        this.f55955m = new ObservableField(new in.swiggy.android.dls.textview.q(EmptyList.f87280a, 14));
        this.n = new ObservableField("");
        this.o = new ObservableInt(17);
        this.p = new ObservableBoolean(false);
        this.q = new ObservableBoolean(false);
        this.r = new ObservableBoolean(false);
        this.s = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    public final void R3() {
        in.swiggy.android.tejas.feature.menu.header.model.a aVar;
        TextStyleV2 textStyleV2L0;
        TextColor textColorP;
        TextDecoration textDecoration;
        in.swiggy.android.tejas.commons.listing.grid.model.TextDecoration textDecoration2;
        String textColor;
        LabelFont fontName;
        DlsFontV2 dlsFontV2B0;
        if (this.f55952j != this.f55953k || (aVar = this.f55946d) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = aVar.c().a().iterator();
        int i2 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            ArrayList arrayList2 = this.s;
            if (!zHasNext) {
                this.f55955m.f(new in.swiggy.android.dls.textview.q(arrayList, 8));
                if (arrayList2.isEmpty()) {
                    return;
                }
                this.f55947e.a(this.f55947e.s("menu", "impression-header-chin", this.f55949g, 9999, arrayList2.toString(), this.f55948f));
                return;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.menu.header.model.g gVar = (in.swiggy.android.tejas.feature.menu.header.model.g) next;
            int i4 = n.f55944a[gVar.c().ordinal()];
            if (i4 == 1) {
                arrayList2.add(gVar.a());
                String strA = gVar.a();
                TextStyle textStyleB = gVar.b();
                if (textStyleB == null || (fontName = textStyleB.getFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(fontName, DlsFontV2.V2Body3NeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                }
                TextStyle textStyleB2 = gVar.b();
                if (textStyleB2 == null || (textColor = textStyleB2.getTextColor()) == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(textColor, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                    textColorP = TextColor.COLOR_NEGATIVE_SUB;
                }
                TextStyle textStyleB3 = gVar.b();
                if (textStyleB3 == null || (textDecoration2 = textStyleB3.getTextDecoration()) == null) {
                    textDecoration = TextDecoration.NONE;
                } else {
                    int i5 = p.f55968a[textDecoration2.ordinal()];
                    if (i5 == 1) {
                        textDecoration = TextDecoration.STRIKE_THROUGH;
                    } else if (i5 == 2) {
                        textDecoration = TextDecoration.UNDERLINE;
                    } else {
                        if (i5 != 3) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        textDecoration = TextDecoration.NONE;
                    }
                    if (textDecoration == null) {
                        textDecoration = TextDecoration.NONE;
                    }
                }
                arrayList.add(new in.swiggy.android.dls.textview.o(strA, new in.swiggy.android.dls.textview.y(textStyleV2L0, textColorP, textDecoration, false)));
            } else if (i4 == 2) {
                Drawable drawable = (Drawable) this.f55954l.get(Integer.valueOf(i2));
                if (drawable != null) {
                    arrayList.add(new in.swiggy.android.dls.textview.n(drawable, (Integer) null, 6));
                }
            } else if (i4 != 3) {
                androidx.work.impl.model.p.j();
                return;
            }
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z;
        List<in.swiggy.android.tejas.feature.menu.header.model.g> listA;
        in.swiggy.android.tejas.feature.menu.header.model.a aVar = this.f55946d;
        if (aVar == null) {
            return;
        }
        this.p.f(true);
        boolean z2 = aVar.b() instanceof MediaItem.ImageMediaItem;
        ObservableField observableField = this.n;
        if (z2) {
            MediaItem mediaItemB = aVar.b();
            mediaItemB.getClass();
            String assetId = ((MediaItem.ImageMediaItem) mediaItemB).getAssetId();
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f55951i;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            observableField.f(((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), assetId));
        }
        if (com.google.android.play.core.appupdate.b.v0((String) observableField.b)) {
            this.q.f(true);
            this.o.f(8388611);
        }
        in.swiggy.android.tejas.feature.menu.header.model.h hVarC = aVar.c();
        int i2 = 0;
        if (hVarC == null || (listA = hVarC.a()) == null) {
            z = false;
        } else {
            z = false;
            for (in.swiggy.android.tejas.feature.menu.header.model.g gVar : listA) {
                if (gVar.c() == TokenType.TEXT && gVar.a().length() != 0) {
                    z = true;
                }
            }
        }
        if (z) {
            this.r.f(true);
            for (Object obj : aVar.c().a()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.tejas.feature.menu.header.model.g gVar2 = (in.swiggy.android.tejas.feature.menu.header.model.g) obj;
                if (gVar2.c() == TokenType.IMAGE) {
                    this.f55953k++;
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f55951i;
                    if (cVar2 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), gVar2.a());
                    in.swiggy.android.commonsui.utils.dls.i iVar = this.f55950h;
                    if (iVar == null) {
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    }
                    in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.PASSIVE, null, 2).R(strA, new androidx.compose.foundation.gestures.k0(this, i2, 14));
                }
                i2 = i3;
            }
            if (this.f55953k == 0) {
                R3();
            }
        }
    }
}
