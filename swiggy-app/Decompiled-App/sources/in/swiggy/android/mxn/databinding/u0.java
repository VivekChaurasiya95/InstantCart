package in.swiggy.android.mxn.databinding;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableField;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.SpotlightTooltipView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 extends androidx.databinding.z {
    public long A;
    public final SpotlightTooltipView w;
    public in.swiggy.android.mxn.instamart.grid.viewModel.c x;
    public t0 y;
    public t0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        SpotlightTooltipView spotlightTooltipView = (SpotlightTooltipView) objArrX[1];
        this.w = spotlightTooltipView;
        this.A = -1L;
        frameLayout.setTag(null);
        spotlightTooltipView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.instamart.grid.viewModel.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.instamart.grid.viewModel.c cVar) {
        this.x = cVar;
        synchronized (this) {
            this.A |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        ToolTipConfig toolTipConfig;
        in.swiggy.dls.im.componentkit.items.tooltip.a aVar;
        t0 t0Var;
        t0 t0Var2;
        in.swiggy.dls.im.componentkit.items.tooltip.b bVar;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mxn.instamart.grid.viewModel.c cVar = this.x;
        int i2 = 1;
        Boolean bool = null;
        if ((63 & j2) != 0) {
            j3 = 0;
            int i3 = 0;
            if ((j2 & 49) == 0) {
                aVar = null;
            } else {
                ObservableField observableField3 = cVar != null ? cVar.f59827l : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    aVar = (in.swiggy.dls.im.componentkit.items.tooltip.a) observableField3.e();
                } else {
                    aVar = null;
                }
            }
            if ((j2 & 48) == 0 || cVar == null) {
                j5 = 56;
                t0Var = null;
                t0Var2 = null;
            } else {
                t0Var = this.y;
                if (t0Var == null) {
                    t0Var = new t0(i2);
                    this.y = t0Var;
                }
                t0Var.b = cVar;
                j5 = 56;
                t0Var2 = this.z;
                if (t0Var2 == null) {
                    t0Var2 = new t0(i3);
                    this.z = t0Var2;
                }
                t0Var2.b = cVar;
            }
            if ((j2 & 54) != 0) {
                if (cVar != null) {
                    observableField = cVar.f59828m;
                    observableField2 = cVar.n;
                } else {
                    observableField = null;
                    observableField2 = null;
                }
                R(1, observableField);
                j4 = 54;
                R(2, observableField2);
                toolTipConfig = observableField != null ? (ToolTipConfig) observableField.e() : null;
                bVar = observableField2 != null ? (in.swiggy.dls.im.componentkit.items.tooltip.b) observableField2.e() : null;
            } else {
                j4 = 54;
                toolTipConfig = null;
                bVar = null;
            }
            if ((j2 & j5) != 0) {
                ObservableField observableField4 = cVar != null ? cVar.o : null;
                R(3, observableField4);
                if (observableField4 != null) {
                    bool = (Boolean) observableField4.e();
                }
            }
        } else {
            j3 = 0;
            j4 = 54;
            j5 = 56;
            toolTipConfig = null;
            aVar = null;
            t0Var = null;
            t0Var2 = null;
            bVar = null;
        }
        if ((j2 & 49) != j3) {
            SpotlightTooltipView spotlightTooltipView = this.w;
            spotlightTooltipView.getClass();
            if (aVar != null) {
                spotlightTooltipView.setSpotlightConfig(aVar);
            }
        }
        if ((j2 & 48) != j3) {
            this.w.setOnOverlayClickListener(t0Var);
            this.w.setOnTooltipClickListener(t0Var2);
        }
        if ((j2 & j5) != j3) {
            SpotlightTooltipView spotlightTooltipView2 = this.w;
            int iN = androidx.databinding.z.n(spotlightTooltipView2, in.swiggy.android.commonsui.ui.f.white80);
            spotlightTooltipView2.getClass();
            spotlightTooltipView2.b = spotlightTooltipView2.getResources().getDisplayMetrics().density * 30.0f;
            spotlightTooltipView2.u.setMaskFilter(new BlurMaskFilter(spotlightTooltipView2.b, BlurMaskFilter.Blur.NORMAL));
            spotlightTooltipView2.f84099c = iN;
            if (bool != null) {
                spotlightTooltipView2.f84100d = bool.booleanValue();
            }
            spotlightTooltipView2.u.setColor(spotlightTooltipView2.f84099c);
            spotlightTooltipView2.invalidate();
        }
        if ((j2 & j4) != j3) {
            SpotlightTooltipView spotlightTooltipView3 = this.w;
            spotlightTooltipView3.getClass();
            if (toolTipConfig == null || bVar == null) {
                return;
            }
            spotlightTooltipView3.f84104h = toolTipConfig.d();
            spotlightTooltipView3.n = spotlightTooltipView3.getResources().getDisplayMetrics().density * 30.0f;
            spotlightTooltipView3.o = spotlightTooltipView3.getResources().getDisplayMetrics().density * 12.0f;
            spotlightTooltipView3.r = spotlightTooltipView3.getResources().getDisplayMetrics().density * 16.0f;
            spotlightTooltipView3.f84105i = toolTipConfig.getF84074a();
            spotlightTooltipView3.f84106j = toolTipConfig.getB() - toolTipConfig.getF84077e().bottom;
            in.swiggy.dls.im.componentkit.items.tooltip.c cVar2 = spotlightTooltipView3.f84101e;
            if (cVar2 != null) {
                spotlightTooltipView3.removeView(cVar2);
            }
            spotlightTooltipView3.f84103g = bVar;
            Context context = spotlightTooltipView3.getContext();
            context.getClass();
            in.swiggy.dls.im.componentkit.items.tooltip.c cVar3 = new in.swiggy.dls.im.componentkit.items.tooltip.c(context);
            cVar3.setLayoutParams(spotlightTooltipView3.f84098a.f84140h ? new FrameLayout.LayoutParams(-2, -2) : new FrameLayout.LayoutParams((int) toolTipConfig.getF84074a(), (int) toolTipConfig.getB()));
            Function0 function0 = spotlightTooltipView3.f84102f;
            if (function0 != null) {
                cVar3.setClickable(true);
                cVar3.setFocusable(true);
                cVar3.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(22, function0));
            }
            if (toolTipConfig.getF84080h() != null || toolTipConfig.getF84081i() != null || toolTipConfig.getF84082j() != null) {
                Float f84129i = toolTipConfig.getF84080h();
                Integer f84130j = toolTipConfig.getF84081i();
                Boolean f84131k = toolTipConfig.getF84082j();
                Paint paint = cVar3.q;
                if (f84129i != null) {
                    cVar3.f84153m = f84129i.floatValue() * cVar3.getResources().getDisplayMetrics().density;
                    paint.setMaskFilter(new BlurMaskFilter(cVar3.f84153m, BlurMaskFilter.Blur.NORMAL));
                }
                if (f84130j != null) {
                    int iIntValue = f84130j.intValue();
                    cVar3.n = iIntValue;
                    paint.setColor(iIntValue);
                }
                if (f84131k != null) {
                    cVar3.o = f84131k.booleanValue();
                }
                cVar3.d();
                cVar3.requestLayout();
                cVar3.invalidate();
            }
            if (toolTipConfig.getF84083k() != null || toolTipConfig.getF84084l() != null || toolTipConfig.getF84085m() != null) {
                Integer f84132l = toolTipConfig.getF84083k();
                Float f84133m = toolTipConfig.getF84084l();
                Boolean n = toolTipConfig.getF84085m();
                Paint paint2 = cVar3.f84152l;
                if (f84132l != null) {
                    paint2.setColor(f84132l.intValue());
                }
                if (f84133m != null) {
                    paint2.setStrokeWidth(f84133m.floatValue() * cVar3.getResources().getDisplayMetrics().density);
                }
                if (n != null) {
                    cVar3.p = n.booleanValue();
                }
                cVar3.invalidate();
            }
            cVar3.setChromeConfig(toolTipConfig.d());
            in.swiggy.dls.im.componentkit.items.tooltip.b bVar2 = spotlightTooltipView3.f84103g;
            if (bVar2 != null) {
                Context context2 = cVar3.getContext();
                context2.getClass();
                View viewB = bVar2.b(context2, toolTipConfig);
                if (viewB != null) {
                    cVar3.addView(viewB);
                    in.swiggy.dls.im.componentkit.items.tooltip.b bVar3 = spotlightTooltipView3.f84103g;
                    if (bVar3 != null) {
                        bVar3.a(viewB, toolTipConfig);
                    }
                }
            }
            spotlightTooltipView3.f84101e = cVar3;
            spotlightTooltipView3.addView(cVar3);
            if (spotlightTooltipView3.f84098a.f84140h) {
                cVar3.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(spotlightTooltipView3, 11));
            }
            spotlightTooltipView3.b();
            spotlightTooltipView3.invalidate();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 32L;
        }
        C();
    }
}
