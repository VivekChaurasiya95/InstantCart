package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.dls.do_component_kit.pagesection.ui.PageSectionNavigatorWidgetV2;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends androidx.databinding.z {
    public long A;
    public final PageSectionNavigatorWidgetV2 w;
    public final FrameLayout x;
    public in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a y;
    public Boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        PageSectionNavigatorWidgetV2 pageSectionNavigatorWidgetV2 = (PageSectionNavigatorWidgetV2) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = pageSectionNavigatorWidgetV2;
        this.x = frameLayout;
        this.A = -1L;
        pageSectionNavigatorWidgetV2.setTag(null);
        frameLayout.setTag(null);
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
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) obj);
            return true;
        }
        if (107 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.z = bool;
        synchronized (this) {
            this.A |= 128;
        }
        c(PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        C();
    }

    public final void a0(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar) {
        this.y = aVar;
        synchronized (this) {
            this.A |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX WARN: Code duplicated, block: B:84:0x0104  */
    /* JADX WARN: Code duplicated, block: B:87:0x010b  */
    /* JADX WARN: Code duplicated, block: B:88:0x010e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        in.swiggy.android.dls.compose.filterchip.c cVar;
        int i2;
        int i3;
        int i4;
        int i5;
        in.swiggy.dls.do_component_kit.pagesection.model.b bVar;
        boolean zG;
        long j5;
        int i6;
        int i7;
        float dimension;
        float dimension2;
        ObservableInt observableInt;
        in.swiggy.dls.do_component_kit.pagesection.model.b bVarF0;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar = this.y;
        Boolean bool = this.z;
        if ((347 & j2) != 0) {
            if ((j2 & 321) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt4 = aVar != null ? aVar.n : null;
                R(0, observableInt4);
                if (observableInt4 != null) {
                    i3 = observableInt4.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 320) == 0 || aVar == null) {
                cVar = null;
                bVarF0 = null;
            } else {
                cVar = aVar.z;
                bVarF0 = aVar.F0();
            }
            if ((j2 & 322) != 0) {
                ObservableInt observableInt5 = aVar != null ? aVar.y : null;
                j4 = 336;
                R(1, observableInt5);
                i2 = observableInt5 != null ? observableInt5.b : 0;
                if ((j2 & 328) == 0) {
                    i4 = 0;
                } else {
                    if (aVar != null) {
                        observableInt3 = aVar.x;
                    } else {
                        observableInt3 = null;
                    }
                    R(3, observableInt3);
                    if (observableInt3 != null) {
                        i4 = observableInt3.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (aVar != null) {
                        observableInt2 = aVar.o;
                    } else {
                        observableInt2 = null;
                    }
                    j3 = 328;
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                        bVar = bVarF0;
                    }
                } else {
                    j3 = 328;
                }
                bVar = bVarF0;
                i5 = 0;
            } else {
                j4 = 336;
            }
            if ((j2 & 328) == 0) {
                i4 = 0;
            } else {
                if (aVar != null) {
                    observableInt3 = aVar.x;
                } else {
                    observableInt3 = null;
                }
                R(3, observableInt3);
                if (observableInt3 != null) {
                    i4 = observableInt3.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j4) != 0) {
                if (aVar != null) {
                    observableInt2 = aVar.o;
                } else {
                    observableInt2 = null;
                }
                j3 = 328;
                R(4, observableInt2);
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                    bVar = bVarF0;
                }
            } else {
                j3 = 328;
            }
            bVar = bVarF0;
            i5 = 0;
        } else {
            j3 = 328;
            j4 = 336;
            cVar = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            bVar = null;
        }
        if ((j2 & 484) != 0) {
            zG = androidx.databinding.z.G(bool);
            if ((j2 & 452) != 0) {
                j2 = zG ? j2 | FileUtils.ONE_KB : j2 | 512;
            }
            if ((j2 & 480) != 0) {
                j2 = zG ? j2 | 4096 : j2 | 2048;
            }
        } else {
            zG = false;
        }
        if ((j2 & 2560) != 0) {
            if ((j2 & 512) != 0) {
                ObservableInt observableInt6 = aVar != null ? aVar.p : null;
                j5 = 322;
                R(2, observableInt6);
                i7 = observableInt6 != null ? observableInt6.b : 0;
                if ((j2 & 2048) == 0) {
                    i6 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.q;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        i6 = observableInt.b;
                    } else {
                        i6 = 0;
                    }
                }
            } else {
                j5 = 322;
            }
            if ((j2 & 2048) == 0) {
                i6 = 0;
            } else {
                if (aVar != null) {
                    observableInt = aVar.q;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                    i6 = observableInt.b;
                } else {
                    i6 = 0;
                }
            }
        } else {
            j5 = 322;
            i6 = 0;
            i7 = 0;
        }
        long j6 = j2 & 452;
        if (j6 != 0) {
            dimension = zG ? this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_4dp) : i7;
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        long j7 = j2 & 480;
        if (j7 != 0) {
            dimension2 = zG ? this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.margin_12dp) : i6;
        } else {
            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((320 & j2) != 0) {
            this.w.setDataModel(bVar);
            this.w.setScrollListener(cVar);
        }
        if ((384 & j2) != 0) {
            this.w.getClass();
        }
        if ((j2 & j5) != 0) {
            this.w.setSelectedTabPos(i2);
        }
        if ((j2 & j3) != 0) {
            this.w.setTabScrollX(i4);
        }
        if ((j2 & 321) != 0) {
            kotlin.jvm.internal.m.i0(this.x, i3);
        }
        if (j6 != 0) {
            kotlin.jvm.internal.m.j0(this.x, dimension);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.f0(this.x, i5);
        }
        if (j7 != 0) {
            kotlin.jvm.internal.m.e0(this.x, dimension2);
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
            this.A = 256L;
        }
        C();
    }
}
