package androidx.appcompat.widget;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.android.dw.schema.properties.l6;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity;
import in.swiggy.android.dls.typography.TextAppearanceSpanCompat;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes3.dex */
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f709a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f714g;

    public h3(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f711d = layoutParams;
        this.f712e = new Rect();
        this.f713f = new int[2];
        this.f714g = new int[2];
        this.f709a = context;
        View viewInflate = LayoutInflater.from(context).inflate(androidx.appcompat.g.abc_tooltip, (ViewGroup) null);
        this.b = viewInflate;
        this.f710c = (TextView) viewInflate.findViewById(androidx.appcompat.f.message);
        layoutParams.setTitle(h3.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = androidx.appcompat.i.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public int a(int i2) {
        return kotlin.math.c.b(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.f709a)).N(((in.swiggy.android.mvvm.services.k) this.b).n(i2)));
    }

    public void b(SpannableStringBuilder spannableStringBuilder, int i2, int i3, l6 l6Var) {
        com.swiggy.android.dw.renderer.view.ui.view.j jVar = (com.swiggy.android.dw.renderer.view.ui.view.j) this.f709a;
        Typography typography = l6Var.b;
        if (kotlin.text.x.x(typography.toString(), "V2_", false)) {
            TypedArray typedArrayObtainStyledAttributes = jVar.getContext().getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.swiggylynx.utils.f.V(typography).getFontStyleAttr()});
            typedArrayObtainStyledAttributes.getClass();
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            Context context = jVar.getContext();
            context.getClass();
            spannableStringBuilder.setSpan(new TextAppearanceSpanCompat(context, resourceId), i2, i3, 18);
        } else {
            com.swiggy.android.dw.renderer.view.utils.g gVarZ = in.swiggy.android.widget.list.expandable.cta.di.a.z(typography);
            TypedArray typedArrayObtainStyledAttributes2 = jVar.getContext().getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.swiggylynx.utils.f.U(typography).getStyleAttr()});
            typedArrayObtainStyledAttributes2.getClass();
            int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            Context context2 = jVar.getContext();
            context2.getClass();
            spannableStringBuilder.setSpan(new TextAppearanceSpanCompat(context2, resourceId2), i2, i3, 18);
            spannableStringBuilder.setSpan(new com.swiggy.android.dw.renderer.view.utils.d((com.swiggy.android.dw.renderer.view.h) this.b, gVarZ), i2, i3, 18);
        }
        if (l6Var.f26218d) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
        }
        if (l6Var.f26217c) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i2, i3, 33);
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(in.swiggy.android.widget.grid.rxcards.view.di.b.V(l6Var.f26216a)), i2, i3, 18);
    }

    public h3(InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.services.f fVar, IFeatureFlags iFeatureFlags) {
        instamartDiscoveryLandingEntity.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        this.f709a = instamartDiscoveryLandingEntity;
        this.b = cVar;
        this.f710c = fVar;
        this.f711d = iFeatureFlags;
        this.f714g = LazyKt.lazy(new in.swiggy.android.instamart.discovery.landing.compose.screen.o(this, 2));
    }

    public h3(com.swiggy.android.dw.renderer.view.ui.view.j jVar, com.swiggy.android.dw.renderer.view.h hVar) {
        hVar.getClass();
        this.f709a = jVar;
        this.b = hVar;
        this.f710c = "";
        this.f711d = new ArrayList();
        this.f712e = new ArrayList();
        this.f713f = new ArrayList();
        this.f714g = new AtomicInteger(0);
    }

    public h3(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commons.utils.a aVar) {
        cVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        iVar.getClass();
        jVar.getClass();
        aVar.getClass();
        this.f709a = cVar;
        this.b = kVar;
        this.f710c = sharedPreferences;
        this.f711d = iVar;
        this.f712e = jVar;
        this.f713f = aVar;
        this.f714g = new in.swiggy.android.commonapp.search.compose.result.filters.i(5);
    }

    public h3(in.swiggy.android.docombinedinventory.api.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.donetwork.transformers.c cVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.donetwork.transformers.a aVar3, in.swiggy.android.dodigitalmenu.transformers.c cVar3) {
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        cVar2.getClass();
        this.f709a = aVar;
        this.b = bVar;
        this.f710c = aVar2;
        this.f711d = cVar;
        this.f712e = cVar2;
        this.f713f = aVar3;
        this.f714g = cVar3;
    }
}
