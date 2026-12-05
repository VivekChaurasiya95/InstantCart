package in.swiggy.android.track.databinding;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends androidx.databinding.z {
    public long A;
    public final ViewPager2 w;
    public final View x;
    public final DotIndicator y;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        ViewPager2 viewPager2 = (ViewPager2) objArrX[1];
        View view2 = (View) objArrX[3];
        DotIndicator dotIndicator = (DotIndicator) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = viewPager2;
        this.x = view2;
        this.y = dotIndicator;
        this.A = -1L;
        viewPager2.setTag(null);
        view2.setTag(null);
        dotIndicator.setTag(null);
        constraintLayout.setTag(null);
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
                    this.A |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 256;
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
        Z((in.swiggy.android.track.v4.viewmodels.immersiveads.h) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar) {
        this.z = hVar;
        synchronized (this) {
            this.A |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0136  */
    /* JADX WARN: Code duplicated, block: B:103:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x013f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0146  */
    /* JADX WARN: Code duplicated, block: B:109:0x014d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0154  */
    /* JADX WARN: Code duplicated, block: B:112:0x0163  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b4 A[PHI: r11
  0x01b4: PHI (r11v2 androidx.databinding.ObservableArrayList) = (r11v1 androidx.databinding.ObservableArrayList), (r11v4 androidx.databinding.ObservableArrayList) binds: [B:119:0x019c, B:127:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:148:0x01de  */
    /* JADX WARN: Code duplicated, block: B:151:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:154:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:156:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x0211  */
    /* JADX WARN: Code duplicated, block: B:162:0x021e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0222  */
    /* JADX WARN: Code duplicated, block: B:167:0x022b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x022d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0235  */
    /* JADX WARN: Code duplicated, block: B:174:0x023e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0249  */
    /* JADX WARN: Code duplicated, block: B:179:0x0256  */
    /* JADX WARN: Code duplicated, block: B:182:0x0260  */
    /* JADX WARN: Code duplicated, block: B:185:0x0266  */
    /* JADX WARN: Code duplicated, block: B:186:0x0268  */
    /* JADX WARN: Code duplicated, block: B:188:0x026e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0272  */
    /* JADX WARN: Code duplicated, block: B:195:0x0281  */
    /* JADX WARN: Code duplicated, block: B:196:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:199:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:202:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:208:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:211:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:214:0x0301  */
    /* JADX WARN: Code duplicated, block: B:217:0x030c  */
    /* JADX WARN: Code duplicated, block: B:220:0x0317  */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0098  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x0104  */
    /* JADX WARN: Code duplicated, block: B:85:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0113  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    /* JADX WARN: Code duplicated, block: B:92:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:97:0x0129  */
    /* JADX WARN: Code duplicated, block: B:98:0x0130  */
    /* JADX WARN: Instruction removed from duplicated block: B:177:0x0249, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float fD;
        float f2;
        int i2;
        in.swiggy.android.track.v4.viewmodels.immersiveads.g gVar;
        int i3;
        float f3;
        Integer num;
        ObservableArrayList observableArrayList;
        int iF;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar;
        boolean z;
        boolean z2;
        long j6;
        HashMap map;
        boolean z3;
        long j7;
        int i4;
        DotIndicator dotIndicator;
        ViewGroup.LayoutParams layoutParams;
        androidx.constraintlayout.widget.e eVar;
        View view;
        int i5;
        ViewPager2 viewPager2;
        v0 adapter;
        in.swiggy.android.commonsui.ui.binding.b bVar;
        int i6;
        View childAt;
        RecyclerView recyclerView;
        in.swiggy.android.track.v4.viewmodels.immersiveads.g gVar2;
        long j8;
        int iF2;
        boolean z4;
        long j9;
        float f4;
        float dimension;
        int iF3;
        ObservableField observableField;
        Float f5;
        ObservableField observableField2;
        Integer num2;
        ObservableBoolean observableBoolean;
        boolean z5;
        int i7;
        long j10;
        ObservableBoolean observableBoolean2;
        MutableLiveData mutableLiveData;
        Integer num3;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = this.z;
        if ((2047 & j2) != 0) {
            if ((j2 & 1570) != 0) {
                if (hVar != null) {
                    gVar2 = hVar.W;
                    observableField3 = hVar.G;
                    j3 = 1600;
                    observableArrayList = hVar.z;
                } else {
                    j3 = 1600;
                    gVar2 = null;
                    observableField3 = null;
                    observableArrayList = null;
                }
                R(1, observableField3);
                T(5, observableArrayList);
                num = observableField3 != null ? (Integer) observableField3.e() : null;
            } else {
                j3 = 1600;
                gVar2 = null;
                num = null;
                observableArrayList = null;
            }
            if ((j2 & 1537) != 0) {
                ObservableField observableField4 = hVar != null ? hVar.I : null;
                R(0, observableField4);
                iF = androidx.databinding.z.F(observableField4 != null ? (Integer) observableField4.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 1540) != 0) {
                j4 = 1552;
                ObservableField observableField5 = hVar != null ? hVar.Q : null;
                R(2, observableField5);
                fVar = observableField5 != null ? (in.swiggy.dls.common_component_kit.view.dotIndicator.model.f) observableField5.e() : null;
                j8 = j2 & 1576;
                j5 = 65536;
                if (j8 != 0) {
                    if (hVar != null) {
                        mutableLiveData = hVar.A;
                    } else {
                        mutableLiveData = null;
                    }
                    O(3, mutableLiveData);
                    if (mutableLiveData != null) {
                        num3 = (Integer) mutableLiveData.getValue();
                    } else {
                        num3 = null;
                    }
                    iF2 = androidx.databinding.z.F(num3);
                    if (iF2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j8 != 0) {
                        if (z2) {
                            j2 |= 65536;
                        } else {
                            j2 |= 32768;
                        }
                    }
                } else {
                    iF2 = 0;
                    z2 = false;
                }
                if ((j2 & j4) == 0) {
                    z4 = false;
                } else {
                    if (hVar != null) {
                        observableBoolean2 = hVar.B;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                }
                j9 = j2 & j3;
                if (j9 != 0) {
                    if (hVar != null) {
                        observableBoolean = hVar.y;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                    if (j9 != 0) {
                        if (z5) {
                            j10 = 278528;
                        } else {
                            j10 = 139264;
                        }
                        j2 |= j10;
                    }
                    Resources resources = this.y.getResources();
                    if (z5) {
                        i7 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    } else {
                        i7 = in.swiggy.android.mxn.i.dimen_16dp;
                    }
                    dimension = resources.getDimension(i7);
                    if (z5) {
                        f4 = 0.5f;
                    } else {
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                } else {
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 1664) != 0) {
                    if (hVar != null) {
                        observableField2 = hVar.H;
                    } else {
                        observableField2 = null;
                    }
                    R(7, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j2 & 1792) != 0) {
                    if (hVar != null) {
                        observableField = hVar.J;
                    } else {
                        observableField = null;
                    }
                    long j11 = j2;
                    R(8, observableField);
                    if (observableField != null) {
                        f5 = (Float) observableField.e();
                    } else {
                        f5 = null;
                    }
                    z = z4;
                    f3 = dimension;
                    i3 = iF2;
                    gVar = gVar2;
                    i2 = iF3;
                    f2 = f4;
                    fD = androidx.databinding.z.D(f5);
                    j2 = j11;
                } else {
                    z = z4;
                    f3 = dimension;
                    i3 = iF2;
                    gVar = gVar2;
                    i2 = iF3;
                    f2 = f4;
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            } else {
                j4 = 1552;
            }
            j8 = j2 & 1576;
            j5 = 65536;
            if (j8 != 0) {
                if (hVar != null) {
                    mutableLiveData = hVar.A;
                } else {
                    mutableLiveData = null;
                }
                O(3, mutableLiveData);
                if (mutableLiveData != null) {
                    num3 = (Integer) mutableLiveData.getValue();
                } else {
                    num3 = null;
                }
                iF2 = androidx.databinding.z.F(num3);
                if (iF2 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (j8 != 0) {
                    if (z2) {
                        j2 |= 65536;
                    } else {
                        j2 |= 32768;
                    }
                }
            } else {
                iF2 = 0;
                z2 = false;
            }
            if ((j2 & j4) == 0) {
                z4 = false;
            } else {
                if (hVar != null) {
                    observableBoolean2 = hVar.B;
                } else {
                    observableBoolean2 = null;
                }
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            }
            j9 = j2 & j3;
            if (j9 != 0) {
                if (hVar != null) {
                    observableBoolean = hVar.y;
                } else {
                    observableBoolean = null;
                }
                R(6, observableBoolean);
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                } else {
                    z5 = false;
                }
                if (j9 != 0) {
                    if (z5) {
                        j10 = 278528;
                    } else {
                        j10 = 139264;
                    }
                    j2 |= j10;
                }
                Resources resources2 = this.y.getResources();
                if (z5) {
                    i7 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                } else {
                    i7 = in.swiggy.android.mxn.i.dimen_16dp;
                }
                dimension = resources2.getDimension(i7);
                if (z5) {
                    f4 = 0.5f;
                } else {
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            } else {
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 1664) != 0) {
                if (hVar != null) {
                    observableField2 = hVar.H;
                } else {
                    observableField2 = null;
                }
                R(7, observableField2);
                if (observableField2 != null) {
                    num2 = (Integer) observableField2.e();
                } else {
                    num2 = null;
                }
                iF3 = androidx.databinding.z.F(num2);
            } else {
                iF3 = 0;
            }
            if ((j2 & 1792) != 0) {
                if (hVar != null) {
                    observableField = hVar.J;
                } else {
                    observableField = null;
                }
                long j12 = j2;
                R(8, observableField);
                if (observableField != null) {
                    f5 = (Float) observableField.e();
                } else {
                    f5 = null;
                }
                z = z4;
                f3 = dimension;
                i3 = iF2;
                gVar = gVar2;
                i2 = iF3;
                f2 = f4;
                fD = androidx.databinding.z.D(f5);
                j2 = j12;
            } else {
                z = z4;
                f3 = dimension;
                i3 = iF2;
                gVar = gVar2;
                i2 = iF3;
                f2 = f4;
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        } else {
            j3 = 1600;
            j4 = 1552;
            j5 = 65536;
            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            gVar = null;
            i3 = 0;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            num = null;
            observableArrayList = null;
            iF = 0;
            fVar = null;
            z = false;
            z2 = false;
        }
        if ((j2 & 1570) != 0) {
            long j13 = j2;
            map = (HashMap) in.swiggy.android.track.q.f66376f.getF87262a();
            j6 = j13;
        } else {
            j6 = j2;
            map = null;
        }
        if ((j6 & j5) == 0) {
            z3 = false;
        } else {
            if (hVar != null) {
                observableArrayList = hVar.z;
            }
            T(5, observableArrayList);
            if ((observableArrayList != null ? observableArrayList.size() : 0) > 1) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        long j14 = j6 & 1576;
        if (j14 != 0) {
            if (!z2) {
                z3 = false;
            }
            if (j14 != 0) {
                j7 = j6 | (z3 ? 4096L : 2048L);
            } else {
                j7 = j6;
            }
            if (!z3) {
                i4 = 8;
            }
            if ((j7 & 1544) != 0) {
                kotlin.jvm.internal.m.d(this.w, i3);
            }
            if ((j7 & FileUtils.ONE_KB) != 0) {
                ViewPager2 viewPager3 = this.w;
                viewPager3.getClass();
                childAt = viewPager3.getChildAt(0);
                if (childAt instanceof RecyclerView) {
                    recyclerView = (RecyclerView) childAt;
                } else {
                    recyclerView = null;
                }
                if (recyclerView != null) {
                    recyclerView.setNestedScrollingEnabled(false);
                }
                ViewPager2 viewPager4 = this.w;
                viewPager4.getClass();
                viewPager4.setOffscreenPageLimit(1);
            }
            if ((j7 & 1537) != 0) {
                viewPager2 = this.w;
                viewPager2.getClass();
                adapter = viewPager2.getAdapter();
                if (adapter instanceof in.swiggy.android.commonsui.ui.binding.b) {
                    bVar = (in.swiggy.android.commonsui.ui.binding.b) adapter;
                } else {
                    bVar = null;
                }
                i6 = iF + 1;
                if (viewPager2.getCurrentItem() != i6) {
                    if (bVar != null) {
                        bVar.p = true;
                    }
                    viewPager2.setCurrentItem(i6);
                    if (bVar != null) {
                        bVar.p = false;
                    }
                }
            }
            if ((j7 & 1570) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.r(this.w, map, observableArrayList, gVar, num);
            }
            if ((j7 & j4) != 0) {
                view = this.x;
                view.getClass();
                if (!view.isLaidOut()) {
                    view.animate().cancel();
                    view.setAlpha(z ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    if (z) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    view.setVisibility(i5);
                } else if (z) {
                    if (view.getVisibility() == 0 || view.getAlpha() != 1.0f) {
                        view.animate().cancel();
                        view.setVisibility(0);
                        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        view.animate().alpha(1.0f).setDuration(200L).start();
                    }
                } else if (view.getVisibility() != 8) {
                    view.animate().cancel();
                    view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view, 18)).start();
                }
            }
            if ((j7 & j3) != 0) {
                kotlin.jvm.internal.m.i0(this.y, f3);
                dotIndicator = this.y;
                dotIndicator.getClass();
                layoutParams = dotIndicator.getLayoutParams();
                if (layoutParams instanceof androidx.constraintlayout.widget.e) {
                    eVar = (androidx.constraintlayout.widget.e) layoutParams;
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    eVar.E = f2;
                    dotIndicator.setLayoutParams(eVar);
                }
            }
            if ((j7 & 1792) != 0) {
                kotlin.jvm.internal.m.e0(this.y, fD);
            }
            if ((j7 & 1576) != 0) {
                kotlin.jvm.internal.m.d(this.y, i4);
            }
            if ((j7 & 1540) != 0) {
                this.y.setDataModel(fVar);
            }
            if ((j7 & 1664) != 0) {
                DotIndicator dotIndicator2 = this.y;
                dotIndicator2.getClass();
                dotIndicator2.f(i2, false);
            }
        }
        j7 = j6;
        i4 = 0;
        if ((j7 & 1544) != 0) {
            kotlin.jvm.internal.m.d(this.w, i3);
        }
        if ((j7 & FileUtils.ONE_KB) != 0) {
            ViewPager2 viewPager5 = this.w;
            viewPager5.getClass();
            childAt = viewPager5.getChildAt(0);
            if (childAt instanceof RecyclerView) {
                recyclerView = (RecyclerView) childAt;
            } else {
                recyclerView = null;
            }
            if (recyclerView != null) {
                recyclerView.setNestedScrollingEnabled(false);
            }
            ViewPager2 viewPager6 = this.w;
            viewPager6.getClass();
            viewPager6.setOffscreenPageLimit(1);
        }
        if ((j7 & 1537) != 0) {
            viewPager2 = this.w;
            viewPager2.getClass();
            adapter = viewPager2.getAdapter();
            if (adapter instanceof in.swiggy.android.commonsui.ui.binding.b) {
                bVar = (in.swiggy.android.commonsui.ui.binding.b) adapter;
            } else {
                bVar = null;
            }
            i6 = iF + 1;
            if (viewPager2.getCurrentItem() != i6) {
                if (bVar != null) {
                    bVar.p = true;
                }
                viewPager2.setCurrentItem(i6);
                if (bVar != null) {
                    bVar.p = false;
                }
            }
        }
        if ((j7 & 1570) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.r(this.w, map, observableArrayList, gVar, num);
        }
        if ((j7 & j4) != 0) {
            view = this.x;
            view.getClass();
            if (!view.isLaidOut()) {
                view.animate().cancel();
                view.setAlpha(z ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (z) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                view.setVisibility(i5);
            } else if (z) {
                if (view.getVisibility() == 0) {
                    view.animate().cancel();
                    view.setVisibility(0);
                    view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view.animate().alpha(1.0f).setDuration(200L).start();
                } else {
                    view.animate().cancel();
                    view.setVisibility(0);
                    view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view.animate().alpha(1.0f).setDuration(200L).start();
                }
            } else if (view.getVisibility() != 8) {
                view.animate().cancel();
                view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view, 18)).start();
            }
        }
        if ((j7 & j3) != 0) {
            kotlin.jvm.internal.m.i0(this.y, f3);
            dotIndicator = this.y;
            dotIndicator.getClass();
            layoutParams = dotIndicator.getLayoutParams();
            if (layoutParams instanceof androidx.constraintlayout.widget.e) {
                eVar = (androidx.constraintlayout.widget.e) layoutParams;
            } else {
                eVar = null;
            }
            if (eVar != null) {
                eVar.E = f2;
                dotIndicator.setLayoutParams(eVar);
            }
        }
        if ((j7 & 1792) != 0) {
            kotlin.jvm.internal.m.e0(this.y, fD);
        }
        if ((j7 & 1576) != 0) {
            kotlin.jvm.internal.m.d(this.y, i4);
        }
        if ((j7 & 1540) != 0) {
            this.y.setDataModel(fVar);
        }
        if ((j7 & 1664) != 0) {
            DotIndicator dotIndicator3 = this.y;
            dotIndicator3.getClass();
            dotIndicator3.f(i2, false);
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
            this.A = FileUtils.ONE_KB;
        }
        C();
    }
}
