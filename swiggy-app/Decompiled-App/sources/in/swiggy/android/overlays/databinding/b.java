package in.swiggy.android.overlays.databinding;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.foundation.w;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.e;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.h;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.overlays.f;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final SparseIntArray D;
    public final View A;
    public in.swiggy.android.overlays.trackCrouton.ui.a B;
    public long C;
    public final DotIndicator w;
    public final LinearLayout x;
    public final View y;
    public final ViewPager2 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(f.fake_shadow, 5);
        sparseIntArray.put(f.container, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, D);
        DotIndicator dotIndicator = (DotIndicator) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        View view2 = (View) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[2];
        View view3 = (View) objArrX[1];
        this.w = dotIndicator;
        this.x = linearLayout;
        this.y = view2;
        this.z = viewPager2;
        this.A = view3;
        this.C = -1L;
        dotIndicator.setTag(null);
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        viewPager2.setTag(null);
        view3.setTag(null);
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
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 256;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (36 != i2) {
            if (30 != i2) {
                return false;
            }
            return true;
        }
        this.B = (in.swiggy.android.overlays.trackCrouton.ui.a) obj;
        synchronized (this) {
            this.C |= 512;
        }
        c(36);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0160  */
    /* JADX WARN: Code duplicated, block: B:103:0x0168  */
    /* JADX WARN: Code duplicated, block: B:104:0x016b  */
    /* JADX WARN: Code duplicated, block: B:106:0x016f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0171  */
    /* JADX WARN: Code duplicated, block: B:109:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0176  */
    /* JADX WARN: Code duplicated, block: B:112:0x017b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0186  */
    /* JADX WARN: Code duplicated, block: B:118:0x018c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0198  */
    /* JADX WARN: Code duplicated, block: B:123:0x019f  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:188:0x02db  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0118  */
    /* JADX WARN: Code duplicated, block: B:79:0x011b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0123  */
    /* JADX WARN: Code duplicated, block: B:83:0x012a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0134  */
    /* JADX WARN: Code duplicated, block: B:88:0x0137  */
    /* JADX WARN: Code duplicated, block: B:91:0x013f  */
    /* JADX WARN: Code duplicated, block: B:94:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x014d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0150  */
    /* JADX WARN: Code duplicated, block: B:99:0x0159  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v10, types: [in.swiggy.android.commonsui.ui.binding.b] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [in.swiggy.android.commonsui.ui.binding.a, in.swiggy.android.commonsui.ui.binding.b] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r51v0, types: [androidx.databinding.z, in.swiggy.android.overlays.databinding.b] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r8v27 */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        Throwable th;
        long j4;
        long j5;
        int iF;
        int iF2;
        int i2;
        int i3;
        float dimension;
        Integer num;
        Drawable colorDrawable;
        w wVar;
        List list;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar;
        int i4;
        long j6;
        Integer num2;
        boolean z;
        Collection collectionE0;
        boolean z2;
        int iF3;
        long j7;
        MutableLiveData mutableLiveData;
        Integer num3;
        int iF4;
        boolean z3;
        boolean z4;
        int i5;
        long j8;
        long j9;
        ObservableField observableField;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.overlays.trackCrouton.ui.a aVar = this.B;
        if ((3071 & j2) != 0) {
            long j10 = j2 & 2561;
            th = null;
            if (j10 != 0) {
                ObservableField observableField2 = aVar != null ? aVar.f61560e : null;
                R(0, observableField2);
                boolean zG = z.G(observableField2 != null ? (Boolean) observableField2.e() : null);
                if (j10 != 0) {
                    j2 |= zG ? 32768L : 16384L;
                }
                colorDrawable = e.q(this.A.getContext(), zG ? in.swiggy.dls.componentkit.f.dls_ck_gourmet_crouton_container_bg : in.swiggy.android.overlays.e.track_crouton_white_bg);
            } else {
                colorDrawable = null;
            }
            if ((j2 & 2566) != 0) {
                if (aVar != null) {
                    mutableLiveData4 = aVar.t;
                    j4 = 2592;
                    mutableLiveData5 = aVar.r;
                } else {
                    j4 = 2592;
                    mutableLiveData4 = null;
                    mutableLiveData5 = null;
                }
                O(1, mutableLiveData4);
                O(2, mutableLiveData5);
                Integer num4 = mutableLiveData4 != null ? (Integer) mutableLiveData4.getValue() : null;
                Integer num5 = mutableLiveData5 != null ? (Integer) mutableLiveData5.getValue() : null;
                iF3 = z.F(num4);
                iF = z.F(num5);
            } else {
                j4 = 2592;
                iF3 = 0;
                iF = 0;
            }
            if ((j2 & 2688) != 0) {
                if (aVar != null) {
                    wVar = aVar.A;
                    j5 = 2576;
                    mutableLiveData3 = aVar.f61565j;
                } else {
                    j5 = 2576;
                    wVar = null;
                    mutableLiveData3 = null;
                }
                O(7, mutableLiveData3);
                list = mutableLiveData3 != null ? (List) mutableLiveData3.getValue() : null;
            } else {
                j5 = 2576;
                wVar = null;
                list = null;
            }
            if ((j2 & 2568) != 0) {
                MutableLiveData mutableLiveData6 = aVar != null ? aVar.n : null;
                O(3, mutableLiveData6);
                iF2 = z.F(mutableLiveData6 != null ? (Integer) mutableLiveData6.getValue() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & j5) != 0) {
                j3 = 2568;
                ObservableField observableField3 = aVar != null ? aVar.u : null;
                R(4, observableField3);
                fVar = observableField3 != null ? (in.swiggy.dls.common_component_kit.view.dotIndicator.model.f) observableField3.e() : null;
                if ((j2 & j4) == 0) {
                    num = null;
                } else {
                    if (aVar != null) {
                        mutableLiveData2 = aVar.p;
                    } else {
                        mutableLiveData2 = null;
                    }
                    O(5, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        num = (Integer) mutableLiveData2.getValue();
                    } else {
                        num = null;
                    }
                }
                if ((j2 & 2624) != 0) {
                    if (aVar != null) {
                        observableField = aVar.f61566k;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                    }
                }
                j7 = j2 & 2816;
                if (j7 != 0) {
                    if (aVar != null) {
                        mutableLiveData = aVar.f61563h;
                    } else {
                        mutableLiveData = null;
                    }
                    O(8, mutableLiveData);
                    if (mutableLiveData != null) {
                        num3 = (Integer) mutableLiveData.getValue();
                    } else {
                        num3 = null;
                    }
                    iF4 = z.F(num3);
                    if (iF4 == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (iF4 > 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j7 != 0) {
                        if (z3) {
                            j9 = 8192;
                        } else {
                            j9 = 4096;
                        }
                        j2 |= j9;
                    }
                    if ((j2 & 2816) != 0) {
                        if (z4) {
                            j8 = 131072;
                        } else {
                            j8 = 65536;
                        }
                        j2 |= j8;
                    }
                    Resources resources = this.z.getResources();
                    if (z3) {
                        i5 = h.spacing_xx_small;
                    } else {
                        i5 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    }
                    dimension = resources.getDimension(i5);
                    if (z4) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    i3 = iF3;
                } else {
                    i2 = 0;
                    i3 = iF3;
                    dimension = 0.0f;
                }
            } else {
                j3 = 2568;
            }
            if ((j2 & j4) == 0) {
                num = null;
            } else {
                if (aVar != null) {
                    mutableLiveData2 = aVar.p;
                } else {
                    mutableLiveData2 = null;
                }
                O(5, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    num = (Integer) mutableLiveData2.getValue();
                } else {
                    num = null;
                }
            }
            if ((j2 & 2624) != 0) {
                if (aVar != null) {
                    observableField = aVar.f61566k;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                }
            }
            j7 = j2 & 2816;
            if (j7 != 0) {
                if (aVar != null) {
                    mutableLiveData = aVar.f61563h;
                } else {
                    mutableLiveData = null;
                }
                O(8, mutableLiveData);
                if (mutableLiveData != null) {
                    num3 = (Integer) mutableLiveData.getValue();
                } else {
                    num3 = null;
                }
                iF4 = z.F(num3);
                if (iF4 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (iF4 > 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (j7 != 0) {
                    if (z3) {
                        j9 = 8192;
                    } else {
                        j9 = 4096;
                    }
                    j2 |= j9;
                }
                if ((j2 & 2816) != 0) {
                    if (z4) {
                        j8 = 131072;
                    } else {
                        j8 = 65536;
                    }
                    j2 |= j8;
                }
                Resources resources2 = this.z.getResources();
                if (z3) {
                    i5 = h.spacing_xx_small;
                } else {
                    i5 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                dimension = resources2.getDimension(i5);
                if (z4) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                i3 = iF3;
            } else {
                i2 = 0;
                i3 = iF3;
                dimension = 0.0f;
            }
        } else {
            j3 = 2568;
            th = null;
            j4 = 2592;
            j5 = 2576;
            iF = 0;
            iF2 = 0;
            i2 = 0;
            i3 = 0;
            dimension = 0.0f;
            num = null;
            colorDrawable = null;
            wVar = null;
            list = null;
            fVar = null;
        }
        int i6 = ((j2 & 2688) > 0L ? 1 : ((j2 & 2688) == 0L ? 0 : -1));
        ?? r8 = i6 != 0 ? (HashMap) in.swiggy.android.overlays.trackCrouton.ui.viewmapper.a.f61581a.getF87262a() : th;
        if ((j2 & j5) != 0) {
            this.w.setDataModel(fVar);
        }
        if ((j2 & j3) != 0) {
            DotIndicator dotIndicator = this.w;
            dotIndicator.getClass();
            if (iF2 >= 0) {
                dotIndicator.f(iF2, false);
            }
        }
        if ((j2 & 2566) != 0) {
            DotIndicator dotIndicator2 = this.w;
            dotIndicator2.getClass();
            if (iF < 0 || i3 <= 0) {
                i4 = i6;
                j6 = j2;
                num2 = num;
            } else {
                ArrayList arrayList = dotIndicator2.f79856g;
                if (dotIndicator2.g() && i3 > 0) {
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar2 = dotIndicator2.f79855f;
                    if (fVar2 == null) {
                        Intrinsics.l("dataModel");
                        throw th;
                    }
                    int i7 = fVar2.f79871a - i3;
                    b1 b1Var = (b1) new a1(dotIndicator2).iterator();
                    if (!b1Var.hasNext()) {
                        com.google.gson.internal.c.u("Sequence is empty.");
                        return;
                    }
                    Object next = b1Var.next();
                    i4 = i6;
                    ?? r12 = next instanceof LinearLayout ? (LinearLayout) next : th;
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar3 = dotIndicator2.f79855f;
                    if (fVar3 == null) {
                        Intrinsics.l("dataModel");
                        throw th;
                    }
                    j6 = j2;
                    int i8 = fVar3.b;
                    float f2 = fVar3.f79872c;
                    Boolean bool = fVar3.f79873d;
                    Boolean bool2 = fVar3.f79874e;
                    float f3 = fVar3.f79875f;
                    int i9 = fVar3.f79876g;
                    int i10 = fVar3.f79877h;
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.e eVar = fVar3.f79878i;
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.e eVar2 = fVar3.f79879j;
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.e eVar3 = fVar3.f79880k;
                    boolean z5 = fVar3.f79881l;
                    eVar.getClass();
                    eVar2.getClass();
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar4 = new in.swiggy.dls.common_component_kit.view.dotIndicator.model.f(i3, i8, f2, bool, bool2, f3, i9, i10, eVar, eVar2, eVar3, z5);
                    int i11 = i3;
                    dotIndicator2.f79855f = fVar4;
                    int i12 = fVar4.b;
                    num2 = num;
                    if (i12 < 3 || i12 >= i11) {
                        fVar4.b = -1;
                    }
                    for (int i13 = 0; i13 < i7; i13++) {
                        if (!arrayList.isEmpty()) {
                            in.swiggy.dls.common_component_kit.view.dotIndicator.model.b bVar = (in.swiggy.dls.common_component_kit.view.dotIndicator.model.b) arrayList.remove(arrayList.size() - 1);
                            if (r12 != 0) {
                                r12.removeView(bVar.f());
                            }
                        }
                    }
                    dotIndicator2.b -= i7;
                    dotIndicator2.f(iF, true);
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar5 = dotIndicator2.f79855f;
                    if (fVar5 == null) {
                        Intrinsics.l("dataModel");
                        throw th;
                    }
                    if (fVar5.n) {
                        dotIndicator2.f79852c = dotIndicator2.e(fVar5.b);
                    }
                } else {
                    i4 = i6;
                    j6 = j2;
                    num2 = num;
                }
            }
        } else {
            i4 = i6;
            j6 = j2;
            num2 = num;
        }
        if ((j6 & 2816) != 0) {
            this.x.setTag(Integer.valueOf(i2));
            m.d(this.x, i2);
            v.A(this.z, dimension);
        }
        if ((j6 & 2048) != 0) {
            ViewPager2 viewPager2 = this.z;
            viewPager2.getClass();
            viewPager2.setClipChildren(false);
            viewPager2.setClipToPadding(false);
            View childAt = viewPager2.getChildAt(0);
            ?? r0 = childAt instanceof RecyclerView ? (RecyclerView) childAt : th;
            if (r0 != 0) {
                r0.setOverScrollMode(2);
                r0.setClipChildren(false);
                r0.setClipToPadding(false);
            }
        }
        if ((j6 & j4) != 0) {
            ViewPager2 viewPager3 = this.z;
            viewPager3.getClass();
            if (num2 != null && num2.intValue() != -1) {
                v0 adapter = viewPager3.getAdapter();
                ?? r2 = adapter instanceof in.swiggy.android.commonsui.ui.binding.b ? (in.swiggy.android.commonsui.ui.binding.b) adapter : th;
                if (r2 != 0) {
                    q qVar = r2.f32406i;
                    if (qVar == null || (collectionE0 = CollectionsKt.E0(qVar)) == null) {
                        collectionE0 = EmptyList.f87280a;
                    }
                    ArrayList arrayListG0 = CollectionsKt.G0(collectionE0);
                    if (arrayListG0.size() >= 3) {
                        ArrayList arrayListG1 = CollectionsKt.G0(arrayListG0.subList(1, arrayListG0.size() - 1));
                        int size = arrayListG1.size();
                        int iIntValue = num2.intValue();
                        if (iIntValue >= 0 && iIntValue < size) {
                            int currentItem = viewPager3.getCurrentItem() - 1;
                            if (currentItem < 0) {
                                currentItem = 0;
                            }
                            arrayListG1.remove(num2.intValue());
                            if (num2.intValue() < currentItem) {
                                currentItem--;
                                z2 = false;
                            } else if (num2.intValue() == currentItem) {
                                z2 = false;
                                currentItem = Math.max(0, currentItem - 1);
                            } else {
                                z2 = false;
                                int size2 = arrayListG1.size() - 1;
                                if (currentItem > size2) {
                                    currentItem = size2;
                                }
                            }
                            r2.y(arrayListG1);
                            r2.p = true;
                            viewPager3.i(currentItem + 1, z2);
                            r2.p = z2;
                        }
                    }
                }
            }
        }
        if ((j6 & 2624) != 0) {
            ViewPager2 viewPager4 = this.z;
            viewPager4.getClass();
            v0 adapter2 = viewPager4.getAdapter();
            ?? r3 = adapter2 instanceof in.swiggy.android.commonsui.ui.binding.b ? (in.swiggy.android.commonsui.ui.binding.b) adapter2 : th;
            if (r3 != 0) {
                r3.p = true;
            }
            viewPager4.setCurrentItem(viewPager4.getCurrentItem() + 1);
            if (r3 != 0) {
                z = false;
                r3.p = false;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (i4 != 0) {
            u.q(this.z, r8, list, z, wVar);
        }
        if ((j6 & 2561) != 0) {
            View view = this.A;
            view.getClass();
            colorDrawable.getClass();
            Context context = view.getContext();
            context.getClass();
            if (com.facebook.appevents.c.E(context)) {
                colorDrawable = new ColorDrawable(0);
            }
            view.setBackground(colorDrawable);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2048L;
        }
        C();
    }
}
