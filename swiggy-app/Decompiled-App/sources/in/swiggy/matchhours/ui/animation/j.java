package in.swiggy.matchhours.ui.animation;

import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_instamart_item.databinding.b0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f85202a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.matchhours.ui.animation.collapse.b f85203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.matchhours.ui.animation.expand.c f85204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.matchhours.ui.animation.message.b f85205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f85206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f85207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f85208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f85209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u1 f85210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u1 f85211k;

    public j(b0 b0Var) {
        this.f85202a = b0Var;
        final int i2 = 0;
        this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.matchhours.ui.animation.e
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                j jVar = this.b;
                switch (i3) {
                    case 0:
                        return new in.swiggy.matchhours.ui.animation.crossIcon.a((ImageView) jVar.f85202a.f79028e);
                    case 1:
                        return new in.swiggy.matchhours.ui.animation.message.a(jVar.f85205e);
                    case 2:
                        ConstraintLayout constraintLayout = jVar.f85202a.f79027d;
                        constraintLayout.getClass();
                        return new in.swiggy.matchhours.ui.animation.slide.a(constraintLayout);
                    case 3:
                        return new in.swiggy.matchhours.ui.animation.expand.b(jVar.f85204d, (in.swiggy.matchhours.ui.animation.crossIcon.a) jVar.b.getF87262a(), (in.swiggy.matchhours.ui.animation.message.a) jVar.f85206f.getF87262a());
                    default:
                        return new in.swiggy.matchhours.ui.animation.collapse.a(jVar.f85203c);
                }
            }
        });
        DlsTextView dlsTextView = (DlsTextView) b0Var.f79031h;
        FrameLayout frameLayout = (FrameLayout) b0Var.f79029f;
        this.f85203c = new in.swiggy.matchhours.ui.animation.collapse.b(dlsTextView, frameLayout);
        this.f85204d = new in.swiggy.matchhours.ui.animation.expand.c(frameLayout, dlsTextView);
        this.f85205e = new in.swiggy.matchhours.ui.animation.message.b(dlsTextView, (DlsTextView) b0Var.f79032i);
        final int i3 = 1;
        this.f85206f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.matchhours.ui.animation.e
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        return new in.swiggy.matchhours.ui.animation.crossIcon.a((ImageView) jVar.f85202a.f79028e);
                    case 1:
                        return new in.swiggy.matchhours.ui.animation.message.a(jVar.f85205e);
                    case 2:
                        ConstraintLayout constraintLayout = jVar.f85202a.f79027d;
                        constraintLayout.getClass();
                        return new in.swiggy.matchhours.ui.animation.slide.a(constraintLayout);
                    case 3:
                        return new in.swiggy.matchhours.ui.animation.expand.b(jVar.f85204d, (in.swiggy.matchhours.ui.animation.crossIcon.a) jVar.b.getF87262a(), (in.swiggy.matchhours.ui.animation.message.a) jVar.f85206f.getF87262a());
                    default:
                        return new in.swiggy.matchhours.ui.animation.collapse.a(jVar.f85203c);
                }
            }
        });
        final int i4 = 2;
        this.f85207g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.matchhours.ui.animation.e
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                j jVar = this.b;
                switch (i5) {
                    case 0:
                        return new in.swiggy.matchhours.ui.animation.crossIcon.a((ImageView) jVar.f85202a.f79028e);
                    case 1:
                        return new in.swiggy.matchhours.ui.animation.message.a(jVar.f85205e);
                    case 2:
                        ConstraintLayout constraintLayout = jVar.f85202a.f79027d;
                        constraintLayout.getClass();
                        return new in.swiggy.matchhours.ui.animation.slide.a(constraintLayout);
                    case 3:
                        return new in.swiggy.matchhours.ui.animation.expand.b(jVar.f85204d, (in.swiggy.matchhours.ui.animation.crossIcon.a) jVar.b.getF87262a(), (in.swiggy.matchhours.ui.animation.message.a) jVar.f85206f.getF87262a());
                    default:
                        return new in.swiggy.matchhours.ui.animation.collapse.a(jVar.f85203c);
                }
            }
        });
        final int i5 = 3;
        this.f85208h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.matchhours.ui.animation.e
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                j jVar = this.b;
                switch (i6) {
                    case 0:
                        return new in.swiggy.matchhours.ui.animation.crossIcon.a((ImageView) jVar.f85202a.f79028e);
                    case 1:
                        return new in.swiggy.matchhours.ui.animation.message.a(jVar.f85205e);
                    case 2:
                        ConstraintLayout constraintLayout = jVar.f85202a.f79027d;
                        constraintLayout.getClass();
                        return new in.swiggy.matchhours.ui.animation.slide.a(constraintLayout);
                    case 3:
                        return new in.swiggy.matchhours.ui.animation.expand.b(jVar.f85204d, (in.swiggy.matchhours.ui.animation.crossIcon.a) jVar.b.getF87262a(), (in.swiggy.matchhours.ui.animation.message.a) jVar.f85206f.getF87262a());
                    default:
                        return new in.swiggy.matchhours.ui.animation.collapse.a(jVar.f85203c);
                }
            }
        });
        final int i6 = 4;
        this.f85209i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.matchhours.ui.animation.e
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                j jVar = this.b;
                switch (i7) {
                    case 0:
                        return new in.swiggy.matchhours.ui.animation.crossIcon.a((ImageView) jVar.f85202a.f79028e);
                    case 1:
                        return new in.swiggy.matchhours.ui.animation.message.a(jVar.f85205e);
                    case 2:
                        ConstraintLayout constraintLayout = jVar.f85202a.f79027d;
                        constraintLayout.getClass();
                        return new in.swiggy.matchhours.ui.animation.slide.a(constraintLayout);
                    case 3:
                        return new in.swiggy.matchhours.ui.animation.expand.b(jVar.f85204d, (in.swiggy.matchhours.ui.animation.crossIcon.a) jVar.b.getF87262a(), (in.swiggy.matchhours.ui.animation.message.a) jVar.f85206f.getF87262a());
                    default:
                        return new in.swiggy.matchhours.ui.animation.collapse.a(jVar.f85203c);
                }
            }
        });
    }

    public final void a() {
        if (!b.f85178a.isEmpty()) {
            u1 u1Var = this.f85210j;
            if (u1Var != null) {
                u1Var.e(null);
            }
            u1 u1Var2 = this.f85211k;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            CopyOnWriteArrayList copyOnWriteArrayList = c.f85179a;
            Iterator it = copyOnWriteArrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                g1 g1Var = (g1) it.next();
                if (g1Var != null) {
                    g1Var.e(null);
                }
            }
            copyOnWriteArrayList.clear();
            Iterator it2 = b.f85178a.iterator();
            it2.getClass();
            while (it2.hasNext()) {
                ((a) it2.next()).a();
            }
            Iterator it3 = b.f85178a.iterator();
            it3.getClass();
            while (it3.hasNext()) {
                ((a) it3.next()).b();
            }
        }
        in.swiggy.matchhours.ui.animation.crossIcon.a aVar = (in.swiggy.matchhours.ui.animation.crossIcon.a) this.b.getF87262a();
        aVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = b.f85178a;
        copyOnWriteArrayList2.add(aVar);
        in.swiggy.matchhours.ui.animation.message.a aVar2 = (in.swiggy.matchhours.ui.animation.message.a) this.f85206f.getF87262a();
        aVar2.getClass();
        copyOnWriteArrayList2.add(aVar2);
        in.swiggy.matchhours.ui.animation.expand.b bVarB = b();
        bVarB.getClass();
        copyOnWriteArrayList2.add(bVarB);
        in.swiggy.matchhours.ui.animation.slide.a aVar3 = (in.swiggy.matchhours.ui.animation.slide.a) this.f85207g.getF87262a();
        aVar3.getClass();
        copyOnWriteArrayList2.add(aVar3);
        in.swiggy.matchhours.ui.animation.collapse.a aVar4 = (in.swiggy.matchhours.ui.animation.collapse.a) this.f85209i.getF87262a();
        aVar4.getClass();
        copyOnWriteArrayList2.add(aVar4);
    }

    public final in.swiggy.matchhours.ui.animation.expand.b b() {
        return (in.swiggy.matchhours.ui.animation.expand.b) this.f85208h.getF87262a();
    }
}
