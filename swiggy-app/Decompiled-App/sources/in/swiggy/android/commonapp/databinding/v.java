package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.categoryTab.TopNavigationTabBarV2;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import java.util.List;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends androidx.databinding.z {
    public final FrameLayout w;
    public final TopNavigationTabBarV2 x;
    public in.swiggy.android.discovery.category.c y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        TopNavigationTabBarV2 topNavigationTabBarV2 = (TopNavigationTabBarV2) objArrX[1];
        this.w = frameLayout;
        this.x = topNavigationTabBarV2;
        this.z = -1L;
        frameLayout.setTag(null);
        topNavigationTabBarV2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 256;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.category.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.category.c cVar) {
        this.y = cVar;
        synchronized (this) {
            this.z |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:73:0x0100  */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        BottomBarItemThemeConfig bottomBarItemThemeConfig;
        in.swiggy.android.discovery.category.b bVar;
        androidx.activity.f0 f0Var;
        boolean z4;
        List list;
        boolean z5;
        boolean z6;
        boolean z7;
        int i3;
        ObservableFloat observableFloat;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        ObservableBoolean observableBoolean5;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.discovery.category.c cVar = this.y;
        long j6 = 1540;
        if ((2047 & j2) != 0) {
            if ((j2 & 1587) != 0) {
                if (cVar != null) {
                    observableBoolean4 = cVar.A;
                    observableBoolean3 = cVar.B;
                    j3 = 1792;
                    observableBoolean5 = cVar.C;
                    observableField2 = cVar.z;
                } else {
                    j3 = 1792;
                    observableBoolean3 = null;
                    observableBoolean4 = null;
                    observableBoolean5 = null;
                    observableField2 = null;
                }
                R(0, observableBoolean4);
                R(1, observableBoolean3);
                R(4, observableBoolean5);
                R(5, observableField2);
                z6 = observableBoolean4 != null ? observableBoolean4.b : false;
                z2 = observableBoolean3 != null ? observableBoolean3.b : false;
                z3 = observableBoolean5 != null ? observableBoolean5.b : false;
                bottomBarItemThemeConfig = observableField2 != null ? (BottomBarItemThemeConfig) observableField2.e() : null;
                if ((j2 & 1536) != 0 || cVar == null) {
                    j4 = 1728;
                    bVar = null;
                    f0Var = null;
                } else {
                    bVar = cVar.H;
                    j4 = 1728;
                    f0Var = cVar.G;
                }
                if ((j2 & 1540) != 0) {
                    if (cVar != null) {
                        observableBoolean2 = cVar.D;
                    } else {
                        observableBoolean2 = null;
                    }
                    j5 = 1544;
                    R(2, observableBoolean2);
                    z4 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (cVar != null) {
                            observableBoolean = cVar.y;
                        } else {
                            observableBoolean = null;
                        }
                        R(3, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.w;
                            observableField = cVar.F;
                        } else {
                            observableInt = null;
                            observableField = null;
                        }
                        R(6, observableInt);
                        R(7, observableField);
                        if (observableInt != null) {
                            i3 = observableInt.b;
                        } else {
                            i3 = 0;
                        }
                        if (observableField != null) {
                            list = (List) observableField.e();
                        } else {
                            list = null;
                        }
                    } else {
                        j6 = 1540;
                        list = null;
                        i3 = 0;
                    }
                    if ((j2 & j3) == 0) {
                        i2 = i3;
                        z5 = z6;
                        z = z7;
                        f2 = 0.0f;
                    } else {
                        if (cVar != null) {
                            observableFloat = cVar.I;
                        } else {
                            observableFloat = null;
                        }
                        R(8, observableFloat);
                        if (observableFloat != null) {
                            boolean z8 = z7;
                            f2 = observableFloat.b;
                            i2 = i3;
                            z5 = z6;
                            z = z8;
                        } else {
                            i2 = i3;
                            z5 = z6;
                            z = z7;
                            f2 = 0.0f;
                        }
                    }
                } else {
                    j5 = 1544;
                }
                if ((j2 & j5) == 0) {
                    z7 = false;
                } else {
                    if (cVar != null) {
                        observableBoolean = cVar.y;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.w;
                        observableField = cVar.F;
                    } else {
                        observableInt = null;
                        observableField = null;
                    }
                    R(6, observableInt);
                    R(7, observableField);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                    if (observableField != null) {
                        list = (List) observableField.e();
                    } else {
                        list = null;
                    }
                } else {
                    j6 = 1540;
                    list = null;
                    i3 = 0;
                }
                if ((j2 & j3) == 0) {
                    i2 = i3;
                    z5 = z6;
                    z = z7;
                    f2 = 0.0f;
                } else {
                    if (cVar != null) {
                        observableFloat = cVar.I;
                    } else {
                        observableFloat = null;
                    }
                    R(8, observableFloat);
                    if (observableFloat != null) {
                        boolean z9 = z7;
                        f2 = observableFloat.b;
                        i2 = i3;
                        z5 = z6;
                        z = z9;
                    } else {
                        i2 = i3;
                        z5 = z6;
                        z = z7;
                        f2 = 0.0f;
                    }
                }
            } else {
                j3 = 1792;
                z6 = false;
                z2 = false;
                z3 = false;
            }
            if ((j2 & 1536) != 0) {
                j4 = 1728;
                bVar = null;
                f0Var = null;
            } else {
                j4 = 1728;
                bVar = null;
                f0Var = null;
            }
            if ((j2 & 1540) != 0) {
                if (cVar != null) {
                    observableBoolean2 = cVar.D;
                } else {
                    observableBoolean2 = null;
                }
                j5 = 1544;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & j5) == 0) {
                    z7 = false;
                } else {
                    if (cVar != null) {
                        observableBoolean = cVar.y;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.w;
                        observableField = cVar.F;
                    } else {
                        observableInt = null;
                        observableField = null;
                    }
                    R(6, observableInt);
                    R(7, observableField);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                    if (observableField != null) {
                        list = (List) observableField.e();
                    } else {
                        list = null;
                    }
                } else {
                    j6 = 1540;
                    list = null;
                    i3 = 0;
                }
                if ((j2 & j3) == 0) {
                    i2 = i3;
                    z5 = z6;
                    z = z7;
                    f2 = 0.0f;
                } else {
                    if (cVar != null) {
                        observableFloat = cVar.I;
                    } else {
                        observableFloat = null;
                    }
                    R(8, observableFloat);
                    if (observableFloat != null) {
                        boolean z10 = z7;
                        f2 = observableFloat.b;
                        i2 = i3;
                        z5 = z6;
                        z = z10;
                    } else {
                        i2 = i3;
                        z5 = z6;
                        z = z7;
                        f2 = 0.0f;
                    }
                }
            } else {
                j5 = 1544;
            }
            if ((j2 & j5) == 0) {
                z7 = false;
            } else {
                if (cVar != null) {
                    observableBoolean = cVar.y;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z7 = observableBoolean.b;
                } else {
                    z7 = false;
                }
            }
            if ((j2 & j4) != 0) {
                if (cVar != null) {
                    observableInt = cVar.w;
                    observableField = cVar.F;
                } else {
                    observableInt = null;
                    observableField = null;
                }
                R(6, observableInt);
                R(7, observableField);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
                if (observableField != null) {
                    list = (List) observableField.e();
                } else {
                    list = null;
                }
            } else {
                j6 = 1540;
                list = null;
                i3 = 0;
            }
            if ((j2 & j3) == 0) {
                i2 = i3;
                z5 = z6;
                z = z7;
                f2 = 0.0f;
            } else {
                if (cVar != null) {
                    observableFloat = cVar.I;
                } else {
                    observableFloat = null;
                }
                R(8, observableFloat);
                if (observableFloat != null) {
                    boolean z11 = z7;
                    f2 = observableFloat.b;
                    i2 = i3;
                    z5 = z6;
                    z = z11;
                } else {
                    i2 = i3;
                    z5 = z6;
                    z = z7;
                    f2 = 0.0f;
                }
            }
        } else {
            j6 = 1540;
            j3 = 1792;
            j4 = 1728;
            j5 = 1544;
            f2 = 0.0f;
            i2 = 0;
            z = false;
            z2 = false;
            z3 = false;
            bottomBarItemThemeConfig = null;
            bVar = null;
            f0Var = null;
            z4 = false;
            list = null;
            z5 = false;
        }
        if ((j2 & j3) != 0) {
            this.w.setAlpha(f2);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & 1536) != 0) {
            TopNavigationTabBarV2 topNavigationTabBarV2 = this.x;
            int i4 = TopNavigationTabBarV2.B;
            topNavigationTabBarV2.getClass();
            topNavigationTabBarV2.setOnTabClickListener(f0Var);
            TopNavigationTabBarV2 topNavigationTabBarV3 = this.x;
            topNavigationTabBarV3.getClass();
            topNavigationTabBarV3.setImpressionDelegate(bVar);
        }
        if ((j2 & j6) != 0) {
            TopNavigationTabBarV2 topNavigationTabBarV4 = this.x;
            int i5 = TopNavigationTabBarV2.B;
            topNavigationTabBarV4.getClass();
            topNavigationTabBarV4.setStoryMode(z4);
        }
        if ((j2 & 1587) != 0) {
            TopNavigationTabBarV2.g(this.x, bottomBarItemThemeConfig, Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z5));
        }
        if ((j2 & j4) != 0) {
            TopNavigationTabBarV2.f(this.x, list, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = FileUtils.ONE_KB;
        }
        C();
    }
}
