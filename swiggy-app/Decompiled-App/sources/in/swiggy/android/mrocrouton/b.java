package in.swiggy.android.mrocrouton;

import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.h;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.cardcontainer.o;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f57486a;
    public static final d b;

    static {
        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.f44051l;
        CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
        o oVar = o.b;
        h hVar = h.f44054a;
        in.swiggy.android.dls.cardcontainer.a aVar = new in.swiggy.android.dls.cardcontainer.a(oVar, fVar, hVar, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, 16);
        in.swiggy.android.dls.cardcontainer.a aVar2 = new in.swiggy.android.dls.cardcontainer.a(oVar, fVar, hVar, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, 16);
        in.swiggy.android.dls.cardcontainer.d dVar = new in.swiggy.android.dls.cardcontainer.d(g.dimen_10dp);
        CardThemeColor cardThemeColor2 = CardThemeColor.COLOR_BACKGROUND_TERTIARY;
        l lVar = l.b;
        in.swiggy.android.dls.cardcontainer.a aVar3 = new in.swiggy.android.dls.cardcontainer.a(lVar, dVar, hVar, cardThemeColor2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
        in.swiggy.android.dls.cardcontainer.a aVar4 = new in.swiggy.android.dls.cardcontainer.a(lVar, new in.swiggy.android.dls.cardcontainer.d(g.dimen_10dp), hVar, CardThemeColor.COLOR_POSITIVE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
        in.swiggy.android.dls.cardcontainer.a aVar5 = new in.swiggy.android.dls.cardcontainer.a(lVar, new in.swiggy.android.dls.cardcontainer.d(g.dimen_100dp), hVar, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
        TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        f57486a = new d(aVar, aVar2, aVar3, aVar4, aVar5, textColor, textColor, textColor2, textColor, textColor2);
        TextColor textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        TextColor textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        b = new d(aVar, aVar2, aVar3, aVar4, aVar5, textColor3, textColor3, textColor4, textColor3, textColor4);
    }

    public static d a(boolean z) {
        return z ? b : f57486a;
    }
}
