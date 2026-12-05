package in.swiggy.dls.componentkit.searchbar.hint;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.databinding.h2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SearchQueryHintLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f82001j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f82002a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f82003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f82006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f82007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f82008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f82009i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchQueryHintLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        androidx.viewbinding.a aVarP = androidx.work.impl.utils.a.p(this, SearchQueryHintLayout$binding$1.b);
        aVarP.getClass();
        this.f82002a = (h2) aVarP;
        this.f82003c = new d();
        this.f82007g = "";
        m(false);
    }

    public final b getDataModel() {
        return this.b;
    }

    public final void l(c cVar) {
        b bVar;
        Handler handlerC;
        if (!this.f82004d || this.f82005e) {
            return;
        }
        this.f82005e = true;
        if (this.f82006f != null && (bVar = this.b) != null && (handlerC = bVar.c()) != null) {
            g gVar = this.f82006f;
            if (gVar == null) {
                Intrinsics.l("animationRunnable");
                throw null;
            }
            handlerC.removeCallbacks(gVar);
        }
        if (cVar != null) {
            cVar.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    public final void m(boolean z) {
        boolean z2;
        b bVar;
        a aVarE;
        h2 h2Var = this.f82002a;
        String string = h2Var.b.getText().toString();
        DlsTextView dlsTextView = h2Var.b;
        if (z && string.length() > 0 && (bVar = this.b) != null && (aVarE = bVar.e()) != null) {
            z2 = aVarE.e();
        }
        androidx.work.impl.utils.a.n(dlsTextView, z2);
    }

    public final void n(String str, List list, boolean z) {
        TextColor textColorG;
        list.getClass();
        if (!isAttachedToWindow()) {
            this.f82009i = new e(str, list, z);
            return;
        }
        h2 h2Var = this.f82002a;
        if (str != null && str.length() != 0) {
            DlsTextView dlsTextView = h2Var.b;
            dlsTextView.setText(str);
            b dataModel = getDataModel();
            if (dataModel == null || (textColorG = dataModel.g()) == null) {
                textColorG = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            }
            dlsTextView.setTextColor(textColorG);
            m(true);
        }
        b bVar = this.b;
        long jD = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
        long jF = bVar != null ? bVar.f() : 2000L;
        b bVar2 = this.b;
        if (bVar2 != null) {
            jD = bVar2.d();
        }
        b bVar3 = this.b;
        Handler handlerC = bVar3 != null ? bVar3.c() : null;
        if (this.f82004d) {
            return;
        }
        this.f82004d = true;
        this.f82005e = z;
        g gVar = this.f82006f;
        if (gVar != null && handlerC != null) {
            handlerC.removeCallbacks(gVar);
        }
        DlsTextView dlsTextView2 = h2Var.f80511c;
        DlsTextView dlsTextView3 = h2Var.f80512d;
        DlsTextView dlsTextView4 = h2Var.f80511c;
        CharSequence text = dlsTextView2.getText();
        if (text == null || text.length() == 0) {
            dlsTextView4.setText(this.f82007g);
        }
        d dVar = this.f82003c;
        dVar.f82024a = 0;
        CharSequence text2 = dlsTextView4.getText();
        if (text2 != null) {
            text2.toString();
        }
        dVar.f82025c = dlsTextView4;
        dVar.f82026d = dlsTextView3;
        dlsTextView3.setText("");
        if (dlsTextView4.getY() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            dVar.b = dlsTextView4.getY();
        }
        dVar.f82025c = dlsTextView4;
        dVar.f82026d = dlsTextView3;
        Handler handler = handlerC;
        long j2 = jF;
        g gVar2 = new g(this, list, j2, handler, jD);
        this.f82006f = gVar2;
        if (this.f82005e) {
            return;
        }
        this.f82008h = handler;
        if (handler != null) {
            handler.postDelayed(gVar2, j2);
        }
    }

    public final void o() {
        Handler handlerC;
        this.f82004d = false;
        g gVar = this.f82006f;
        if (gVar != null) {
            Handler handler = this.f82008h;
            if (handler != null) {
                handler.removeCallbacks(gVar);
            }
            b bVar = this.b;
            if (bVar != null && (handlerC = bVar.c()) != null) {
                g gVar2 = this.f82006f;
                if (gVar2 == null) {
                    Intrinsics.l("animationRunnable");
                    throw null;
                }
                handlerC.removeCallbacks(gVar2);
            }
        }
        this.f82008h = null;
        d dVar = this.f82003c;
        dVar.f82025c = null;
        dVar.f82026d = null;
        dVar.f82024a = 0;
        if (this.f82004d) {
            m(false);
        }
        float f2 = dVar.b;
        h2 h2Var = this.f82002a;
        if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            h2Var.f80511c.setY(f2);
            h2Var.f80512d.setY(dVar.b);
        }
        DlsTextView dlsTextView = h2Var.f80511c;
        DlsTextView dlsTextView2 = h2Var.f80512d;
        dlsTextView.setText(this.f82007g);
        h2Var.f80511c.setAlpha(1.0f);
        dlsTextView2.setText("");
        dlsTextView2.setAlpha(1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e eVar = this.f82009i;
        if (eVar != null) {
            n(eVar.a(), eVar.c(), eVar.b());
            this.f82009i = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Handler handlerC;
        this.f82009i = null;
        o();
        g gVar = this.f82006f;
        if (gVar != null) {
            Handler handler = this.f82008h;
            if (handler != null) {
                handler.removeCallbacks(gVar);
            }
            b bVar = this.b;
            if (bVar != null && (handlerC = bVar.c()) != null) {
                g gVar2 = this.f82006f;
                if (gVar2 == null) {
                    Intrinsics.l("animationRunnable");
                    throw null;
                }
                handlerC.removeCallbacks(gVar2);
            }
        }
        b bVar2 = this.b;
        if (bVar2 != null) {
            bVar2.a();
        }
        this.b = null;
        super.onDetachedFromWindow();
    }

    public final void setDataModel(b bVar) {
        Object next;
        this.b = bVar;
        if (bVar != null) {
            h2 h2Var = this.f82002a;
            DlsTextView dlsTextView = h2Var.f80511c;
            DlsTextView dlsTextView2 = h2Var.f80512d;
            dlsTextView.setVisibility(8);
            dlsTextView2.setVisibility(8);
            o();
            List listC = bVar.e().c();
            if (!bVar.e().d()) {
                listC = null;
            }
            List listD = listC != null ? z.d(listC) : bVar.e().c();
            Iterator it = listD.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                }
            } while (!bVar.i());
            String strA = (String) next;
            if (strA == null) {
                strA = bVar.e().a();
            }
            this.f82007g = strA;
            DlsTextView dlsTextView3 = h2Var.b;
            dlsTextView3.setText(bVar.e().b());
            dlsTextView3.setTextStyleV2(bVar.h());
            dlsTextView3.setTextColor(bVar.g());
            String strB = bVar.e().b();
            m(!(strB == null || strB.length() == 0));
            dlsTextView.setText(this.f82007g);
            androidx.work.impl.utils.a.n(dlsTextView, bVar.e().e());
            dlsTextView.setTextColor(bVar.g());
            dlsTextView.setTextStyleV2(bVar.h());
            dlsTextView2.setText("");
            androidx.work.impl.utils.a.n(dlsTextView2, bVar.e().e());
            dlsTextView2.setTextColor(bVar.g());
            dlsTextView2.setTextStyleV2(bVar.h());
            if (bVar.i()) {
                m(true);
                if (!bVar.e().c().isEmpty()) {
                    Context context = getContext();
                    context.getClass();
                    if (!in.swiggy.android.foodcartcommons.services.c.H(context)) {
                        n(null, listD, false);
                    }
                }
            } else {
                dlsTextView.setText(bVar.e().a());
            }
            bVar.j(new in.swiggy.android.widget.restaurant.collection.header.compose.a(26, this, bVar));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchQueryHintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchQueryHintLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SearchQueryHintLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
