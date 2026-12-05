package in.swiggy.android.widget.explore.full.menu.compose.factory;

import android.content.Context;
import android.content.res.TypedArray;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.d;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.glide.e;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.dls.imageloading.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f71358a;
    public final Object b;

    public a(c cVar, in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f71358a = cVar;
        this.b = aVar;
    }

    @Override // in.swiggy.android.dls.imageloading.c
    public void R(String str, in.swiggy.android.dls.imageloading.b bVar) {
        str.getClass();
        Context applicationContext = this.f71358a.f71365c.b.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar2 = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, str, bVar);
        e eVar = (e) com.bumptech.glide.c.b(applicationContext).f(applicationContext);
        eVar.getClass();
        TypedArray typedArrayObtainStyledAttributes = applicationContext.getTheme().obtainStyledAttributes(new int[]{f.imageCardDefaultPlaceholder});
        typedArrayObtainStyledAttributes.getClass();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ((l) ((l) eVar.l().v(resourceId)).W(new in.swiggy.android.commonsui.glide.a(str, (String) this.b)).C(new d(c.f71363e))).K(bVar2).a(new in.swiggy.android.commonsui.glide.b().v(resourceId)).b0();
    }

    public h0 a(in.swiggy.android.widget.explore.full.menu.compose.kit.b bVar) {
        in.swiggy.android.widget.explore.full.menu.compose.kit.d dVar;
        String str = bVar.b;
        List list = bVar.f71368c;
        if (str.length() == 0 || list.isEmpty()) {
            return null;
        }
        List listE0 = CollectionsKt.E0(list);
        String str2 = bVar.f71367a;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = bVar.f71369d;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = bVar.f71370e;
        in.swiggy.android.widget.explore.full.menu.compose.kit.a aVar3 = bVar.f71371f;
        Function0 function0 = bVar.f71372g;
        Function0 function1 = bVar.f71373h;
        str.getClass();
        listE0.getClass();
        in.swiggy.android.widget.explore.full.menu.compose.kit.b bVar2 = new in.swiggy.android.widget.explore.full.menu.compose.kit.b(str2, str, listE0, aVar, aVar2, aVar3, function0, function1);
        String str3 = (String) CollectionsKt.U(listE0);
        if (str3.length() <= 0) {
            str3 = null;
        }
        if (str3 != null) {
            c cVar = this.f71358a;
            k kVar = cVar.f71366d;
            int iS = (int) kVar.s(g.dimen_76dp);
            int iS2 = (int) kVar.s(g.dimen_86dp);
            BusinessLine businessLineR = ((in.swiggy.android.commons.utils.contextservice.b) cVar.f71364a).r();
            businessLineR.getClass();
            dVar = new in.swiggy.android.widget.explore.full.menu.compose.kit.d(str3, new in.swiggy.android.dls.imageloading.a(j.b(cVar.b, false, Integer.valueOf(iS), Integer.valueOf(iS2), true, true, 480), new a(cVar, in.swiggy.android.commons.utils.imageutil.g.f(str3, false, businessLineR, 48))));
        } else {
            dVar = null;
        }
        b bVar3 = new b(bVar2, new in.swiggy.android.widget.explore.full.menu.compose.kit.e(str2, str, dVar, aVar, aVar2), (in.swiggy.android.analytics.interfaces.a) this.b);
        return new h0(bVar3.f71360c, new DefaultExploreFullMenuChildSlotFactory$create$1(1, bVar3, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new DefaultExploreFullMenuChildSlotFactory$create$2(0, bVar3, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }

    public a(c cVar, String str) {
        this.f71358a = cVar;
        this.b = str;
    }
}
