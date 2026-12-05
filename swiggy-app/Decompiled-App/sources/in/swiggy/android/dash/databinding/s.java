package in.swiggy.android.dash.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commonsui.view.plainshimmer.PlainShimmerLayout;
import in.swiggy.android.commonsui.view.smoothlayoutmanager.SwiggySmoothLinearLayoutManager;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends androidx.databinding.z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public final RecyclerView A;
    public final PlainShimmerLayout B;
    public final FrameLayout C;
    public final in.swiggy.android.commonsui.ui.databinding.p D;
    public long E;
    public final j0 w;
    public final AdvancedToolbar x;
    public final View y;
    public in.swiggy.android.dash.timeline.j z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        F = zVar;
        zVar.Q(0, new String[]{"layout_timeline_header"}, new int[]{6}, new int[]{in.swiggy.android.dash.i.layout_timeline_header});
        zVar.Q(5, new String[]{"view_illustration_details"}, new int[]{7}, new int[]{in.swiggy.android.commonsui.ui.l.view_illustration_details});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.generic_tooltip, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(15, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, F, G);
        j0 j0Var = (j0) objArrX[6];
        AdvancedToolbar advancedToolbar = (AdvancedToolbar) objArrX[3];
        View view2 = (View) objArrX[4];
        this.w = j0Var;
        this.x = advancedToolbar;
        this.y = view2;
        this.E = -1L;
        if (j0Var != null) {
            j0Var.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        this.A = recyclerView;
        recyclerView.setTag(null);
        PlainShimmerLayout plainShimmerLayout = (PlainShimmerLayout) objArrX[2];
        this.B = plainShimmerLayout;
        plainShimmerLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[5];
        this.C = frameLayout;
        frameLayout.setTag(null);
        in.swiggy.android.commonsui.ui.databinding.p pVar = (in.swiggy.android.commonsui.ui.databinding.p) objArrX[7];
        this.D = pVar;
        if (pVar != null) {
            pVar.f10148k = this;
        }
        advancedToolbar.setTag(null);
        view2.setTag(null);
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
                    this.E |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16384;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.dash.timeline.j) obj;
        synchronized (this) {
            this.E |= 32768;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0132  */
    /* JADX WARN: Code duplicated, block: B:102:0x0135  */
    /* JADX WARN: Code duplicated, block: B:106:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0141  */
    /* JADX WARN: Code duplicated, block: B:109:0x0146  */
    /* JADX WARN: Code duplicated, block: B:112:0x014f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0152  */
    /* JADX WARN: Code duplicated, block: B:117:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x015d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0160  */
    /* JADX WARN: Code duplicated, block: B:122:0x0168  */
    /* JADX WARN: Code duplicated, block: B:123:0x016f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0178  */
    /* JADX WARN: Code duplicated, block: B:129:0x017d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0185  */
    /* JADX WARN: Code duplicated, block: B:134:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0190  */
    /* JADX WARN: Code duplicated, block: B:137:0x0195  */
    /* JADX WARN: Code duplicated, block: B:140:0x019e  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:150:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    /* JADX WARN: Code duplicated, block: B:45:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0108  */
    /* JADX WARN: Code duplicated, block: B:88:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0113  */
    /* JADX WARN: Code duplicated, block: B:92:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0123  */
    /* JADX WARN: Code duplicated, block: B:98:0x0129  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        String str;
        String str2;
        String str3;
        int i2;
        int i3;
        String str4;
        int i4;
        int i5;
        ObservableArrayList observableArrayList;
        String str5;
        int i6;
        int i7;
        in.swiggy.android.dash.timeline.header.a aVar;
        in.swiggy.android.commonsui.utils.itemanimators.a aVar2;
        Function0 function0;
        int i8;
        String str6;
        String str7;
        in.swiggy.android.dash.timeline.header.a aVar3;
        in.swiggy.android.commonsui.utils.itemanimators.a aVar4;
        Function0 function1;
        int i9;
        String str8;
        ObservableArrayList observableArrayList2;
        String str9;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField4;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        ObservableInt observableInt6;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.dash.timeline.j jVar = this.z;
        if ((131069 & j2) != 0) {
            if ((j2 & 98305) == 0) {
                str6 = null;
            } else {
                ObservableField observableField5 = jVar != null ? jVar.f40957l : null;
                R(0, observableField5);
                if (observableField5 != null) {
                    str6 = (String) observableField5.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 98308) == 0) {
                str7 = null;
            } else {
                ObservableField observableField6 = jVar != null ? jVar.f40947a : null;
                R(2, observableField6);
                if (observableField6 != null) {
                    str7 = (String) observableField6.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 98312) != 0) {
                ObservableInt observableInt7 = jVar != null ? jVar.f40948c : null;
                j4 = 114688;
                R(3, observableInt7);
                i3 = observableInt7 != null ? observableInt7.b : 0;
                if ((j2 & 98320) == 0) {
                    i4 = 0;
                } else {
                    if (jVar != null) {
                        observableInt6 = jVar.Q;
                    } else {
                        observableInt6 = null;
                    }
                    R(4, observableInt6);
                    if (observableInt6 != null) {
                        i4 = observableInt6.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & 98336) != 0) {
                    if (jVar != null) {
                        observableInt5 = jVar.O;
                    } else {
                        observableInt5 = null;
                    }
                    j5 = 106496;
                    R(5, observableInt5);
                    i5 = observableInt5 != null ? observableInt5.b : 0;
                    if ((j2 & 98304) != 0 || jVar == null) {
                        aVar3 = null;
                        aVar4 = null;
                    } else {
                        aVar3 = jVar.K;
                        aVar4 = jVar.R;
                    }
                    if ((j2 & 98368) != 0) {
                        j6 = 102400;
                        if (jVar != null) {
                            observableInt4 = jVar.P;
                        } else {
                            observableInt4 = null;
                        }
                        R(6, observableInt4);
                        i6 = observableInt4 != null ? observableInt4.b : 0;
                        if ((j2 & 98432) != 0) {
                            if (jVar != null) {
                                observableInt3 = jVar.b;
                            } else {
                                observableInt3 = null;
                            }
                            j7 = 100352;
                            R(7, observableInt3);
                            i7 = observableInt3 != null ? observableInt3.b : 0;
                            if ((j2 & 98560) == 0) {
                                function1 = null;
                            } else {
                                if (jVar != null) {
                                    observableField4 = jVar.f40955j;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    function1 = (Function0) observableField4.e();
                                } else {
                                    function1 = null;
                                }
                            }
                            if ((j2 & 98816) != 0) {
                                if (jVar != null) {
                                    observableInt2 = jVar.f40949d;
                                } else {
                                    observableInt2 = null;
                                }
                                j8 = 99328;
                                R(9, observableInt2);
                                i9 = observableInt2 != null ? observableInt2.b : 0;
                                if ((j2 & j8) != 0) {
                                    if (jVar != null) {
                                        observableInt = jVar.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    j3 = j2;
                                    R(10, observableInt);
                                    i8 = observableInt != null ? observableInt.b : 0;
                                    if ((j3 & j7) == 0) {
                                        str8 = null;
                                    } else {
                                        if (jVar != null) {
                                            observableField3 = jVar.f40956k;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(11, observableField3);
                                        if (observableField3 != null) {
                                            str8 = (String) observableField3.e();
                                        } else {
                                            str8 = null;
                                        }
                                    }
                                    if ((j3 & j6) != 0) {
                                        if (jVar != null) {
                                            observableArrayList2 = jVar.L;
                                        } else {
                                            observableArrayList2 = null;
                                        }
                                        T(12, observableArrayList2);
                                    } else {
                                        observableArrayList2 = null;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (jVar != null) {
                                            observableField2 = jVar.f40950e;
                                        } else {
                                            observableField2 = null;
                                        }
                                        str9 = str8;
                                        R(13, observableField2);
                                        str2 = observableField2 != null ? (String) observableField2.e() : null;
                                        if ((j3 & j4) == 0) {
                                            String str10 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str10;
                                            Function0 function2 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function2;
                                            str3 = str9;
                                            str = null;
                                        } else {
                                            if (jVar != null) {
                                                observableField = jVar.f40951f;
                                            } else {
                                                observableField = null;
                                            }
                                            R(14, observableField);
                                            if (observableField != null) {
                                                str = (String) observableField.e();
                                                String str11 = str6;
                                                str4 = str7;
                                                i2 = i9;
                                                aVar2 = aVar4;
                                                str5 = str11;
                                                Function0 function3 = function1;
                                                aVar = aVar3;
                                                observableArrayList = observableArrayList2;
                                                function0 = function3;
                                                str3 = str9;
                                            } else {
                                                String str12 = str6;
                                                str4 = str7;
                                                i2 = i9;
                                                aVar2 = aVar4;
                                                str5 = str12;
                                                Function0 function4 = function1;
                                                aVar = aVar3;
                                                observableArrayList = observableArrayList2;
                                                function0 = function4;
                                                str3 = str9;
                                                str = null;
                                            }
                                        }
                                    } else {
                                        str9 = str8;
                                    }
                                    if ((j3 & j4) == 0) {
                                        String str13 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str13;
                                        Function0 function5 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function5;
                                        str3 = str9;
                                        str = null;
                                    } else {
                                        if (jVar != null) {
                                            observableField = jVar.f40951f;
                                        } else {
                                            observableField = null;
                                        }
                                        R(14, observableField);
                                        if (observableField != null) {
                                            str = (String) observableField.e();
                                            String str14 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str14;
                                            Function0 function6 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function6;
                                            str3 = str9;
                                        } else {
                                            String str15 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str15;
                                            Function0 function7 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function7;
                                            str3 = str9;
                                            str = null;
                                        }
                                    }
                                } else {
                                    j3 = j2;
                                }
                                if ((j3 & j7) == 0) {
                                    str8 = null;
                                } else {
                                    if (jVar != null) {
                                        observableField3 = jVar.f40956k;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(11, observableField3);
                                    if (observableField3 != null) {
                                        str8 = (String) observableField3.e();
                                    } else {
                                        str8 = null;
                                    }
                                }
                                if ((j3 & j6) != 0) {
                                    if (jVar != null) {
                                        observableArrayList2 = jVar.L;
                                    } else {
                                        observableArrayList2 = null;
                                    }
                                    T(12, observableArrayList2);
                                } else {
                                    observableArrayList2 = null;
                                }
                                if ((j3 & j5) != 0) {
                                    if (jVar != null) {
                                        observableField2 = jVar.f40950e;
                                    } else {
                                        observableField2 = null;
                                    }
                                    str9 = str8;
                                    R(13, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        String str16 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str16;
                                        Function0 function8 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function8;
                                        str3 = str9;
                                        str = null;
                                    } else {
                                        if (jVar != null) {
                                            observableField = jVar.f40951f;
                                        } else {
                                            observableField = null;
                                        }
                                        R(14, observableField);
                                        if (observableField != null) {
                                            str = (String) observableField.e();
                                            String str17 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str17;
                                            Function0 function9 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function9;
                                            str3 = str9;
                                        } else {
                                            String str18 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str18;
                                            Function0 function10 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function10;
                                            str3 = str9;
                                            str = null;
                                        }
                                    }
                                } else {
                                    str9 = str8;
                                }
                                if ((j3 & j4) == 0) {
                                    String str19 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str19;
                                    Function0 function11 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str110 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str110;
                                        Function0 function12 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function12;
                                        str3 = str9;
                                    } else {
                                        String str111 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111;
                                        Function0 function13 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function13;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                j8 = 99328;
                            }
                            if ((j2 & j8) != 0) {
                                if (jVar != null) {
                                    observableInt = jVar.S;
                                } else {
                                    observableInt = null;
                                }
                                j3 = j2;
                                R(10, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j7) == 0) {
                                    str8 = null;
                                } else {
                                    if (jVar != null) {
                                        observableField3 = jVar.f40956k;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(11, observableField3);
                                    if (observableField3 != null) {
                                        str8 = (String) observableField3.e();
                                    } else {
                                        str8 = null;
                                    }
                                }
                                if ((j3 & j6) != 0) {
                                    if (jVar != null) {
                                        observableArrayList2 = jVar.L;
                                    } else {
                                        observableArrayList2 = null;
                                    }
                                    T(12, observableArrayList2);
                                } else {
                                    observableArrayList2 = null;
                                }
                                if ((j3 & j5) != 0) {
                                    if (jVar != null) {
                                        observableField2 = jVar.f40950e;
                                    } else {
                                        observableField2 = null;
                                    }
                                    str9 = str8;
                                    R(13, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        String str112 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str112;
                                        Function0 function14 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function14;
                                        str3 = str9;
                                        str = null;
                                    } else {
                                        if (jVar != null) {
                                            observableField = jVar.f40951f;
                                        } else {
                                            observableField = null;
                                        }
                                        R(14, observableField);
                                        if (observableField != null) {
                                            str = (String) observableField.e();
                                            String str113 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str113;
                                            Function0 function15 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function15;
                                            str3 = str9;
                                        } else {
                                            String str114 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str114;
                                            Function0 function16 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function16;
                                            str3 = str9;
                                            str = null;
                                        }
                                    }
                                } else {
                                    str9 = str8;
                                }
                                if ((j3 & j4) == 0) {
                                    String str115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str115;
                                    Function0 function17 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function17;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str116 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str116;
                                        Function0 function18 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function18;
                                        str3 = str9;
                                    } else {
                                        String str117 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str117;
                                        Function0 function19 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function19;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                j3 = j2;
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str118;
                                    Function0 function110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function110;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str119 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str119;
                                        Function0 function111 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111;
                                        str3 = str9;
                                    } else {
                                        String str1110 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1110;
                                        Function0 function112 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function112;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str1111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111;
                                Function0 function113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function113;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1112 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1112;
                                    Function0 function114 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function114;
                                    str3 = str9;
                                } else {
                                    String str1113 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1113;
                                    Function0 function115 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function115;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j7 = 100352;
                        }
                        if ((j2 & 98560) == 0) {
                            function1 = null;
                        } else {
                            if (jVar != null) {
                                observableField4 = jVar.f40955j;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                function1 = (Function0) observableField4.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & 98816) != 0) {
                            if (jVar != null) {
                                observableInt2 = jVar.f40949d;
                            } else {
                                observableInt2 = null;
                            }
                            j8 = 99328;
                            R(9, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j8) != 0) {
                                if (jVar != null) {
                                    observableInt = jVar.S;
                                } else {
                                    observableInt = null;
                                }
                                j3 = j2;
                                R(10, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j7) == 0) {
                                    str8 = null;
                                } else {
                                    if (jVar != null) {
                                        observableField3 = jVar.f40956k;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(11, observableField3);
                                    if (observableField3 != null) {
                                        str8 = (String) observableField3.e();
                                    } else {
                                        str8 = null;
                                    }
                                }
                                if ((j3 & j6) != 0) {
                                    if (jVar != null) {
                                        observableArrayList2 = jVar.L;
                                    } else {
                                        observableArrayList2 = null;
                                    }
                                    T(12, observableArrayList2);
                                } else {
                                    observableArrayList2 = null;
                                }
                                if ((j3 & j5) != 0) {
                                    if (jVar != null) {
                                        observableField2 = jVar.f40950e;
                                    } else {
                                        observableField2 = null;
                                    }
                                    str9 = str8;
                                    R(13, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        String str1114 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1114;
                                        Function0 function116 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function116;
                                        str3 = str9;
                                        str = null;
                                    } else {
                                        if (jVar != null) {
                                            observableField = jVar.f40951f;
                                        } else {
                                            observableField = null;
                                        }
                                        R(14, observableField);
                                        if (observableField != null) {
                                            str = (String) observableField.e();
                                            String str1115 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str1115;
                                            Function0 function117 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function117;
                                            str3 = str9;
                                        } else {
                                            String str1116 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str1116;
                                            Function0 function118 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function118;
                                            str3 = str9;
                                            str = null;
                                        }
                                    }
                                } else {
                                    str9 = str8;
                                }
                                if ((j3 & j4) == 0) {
                                    String str1117 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1117;
                                    Function0 function119 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function119;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str1118 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1118;
                                        Function0 function1110 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1110;
                                        str3 = str9;
                                    } else {
                                        String str1119 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1119;
                                        Function0 function1111 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1111;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                j3 = j2;
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str11110 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11110;
                                    Function0 function1112 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1112;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str11111 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111;
                                        Function0 function1113 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1113;
                                        str3 = str9;
                                    } else {
                                        String str11112 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11112;
                                        Function0 function1114 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1114;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str11113 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11113;
                                Function0 function1115 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1115;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11114;
                                    Function0 function1116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1116;
                                    str3 = str9;
                                } else {
                                    String str11115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11115;
                                    Function0 function1117 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1117;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j8 = 99328;
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str11116 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11116;
                                    Function0 function1118 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1118;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str11117 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11117;
                                        Function0 function1119 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1119;
                                        str3 = str9;
                                    } else {
                                        String str11118 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11118;
                                        Function0 function11110 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11110;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str11119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11119;
                                Function0 function11111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111110 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111110;
                                    Function0 function11112 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11112;
                                    str3 = str9;
                                } else {
                                    String str111111 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111;
                                    Function0 function11113 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11113;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111112;
                                Function0 function11114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11114;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111113 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111113;
                                    Function0 function11115 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11115;
                                    str3 = str9;
                                } else {
                                    String str111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111114;
                                    Function0 function11116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11116;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111115;
                            Function0 function11117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11117;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111116;
                                Function0 function11118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11118;
                                str3 = str9;
                            } else {
                                String str111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111117;
                                Function0 function11119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11119;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j6 = 102400;
                    }
                    if ((j2 & 98432) != 0) {
                        if (jVar != null) {
                            observableInt3 = jVar.b;
                        } else {
                            observableInt3 = null;
                        }
                        j7 = 100352;
                        R(7, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & 98560) == 0) {
                            function1 = null;
                        } else {
                            if (jVar != null) {
                                observableField4 = jVar.f40955j;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                function1 = (Function0) observableField4.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & 98816) != 0) {
                            if (jVar != null) {
                                observableInt2 = jVar.f40949d;
                            } else {
                                observableInt2 = null;
                            }
                            j8 = 99328;
                            R(9, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j8) != 0) {
                                if (jVar != null) {
                                    observableInt = jVar.S;
                                } else {
                                    observableInt = null;
                                }
                                j3 = j2;
                                R(10, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j7) == 0) {
                                    str8 = null;
                                } else {
                                    if (jVar != null) {
                                        observableField3 = jVar.f40956k;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(11, observableField3);
                                    if (observableField3 != null) {
                                        str8 = (String) observableField3.e();
                                    } else {
                                        str8 = null;
                                    }
                                }
                                if ((j3 & j6) != 0) {
                                    if (jVar != null) {
                                        observableArrayList2 = jVar.L;
                                    } else {
                                        observableArrayList2 = null;
                                    }
                                    T(12, observableArrayList2);
                                } else {
                                    observableArrayList2 = null;
                                }
                                if ((j3 & j5) != 0) {
                                    if (jVar != null) {
                                        observableField2 = jVar.f40950e;
                                    } else {
                                        observableField2 = null;
                                    }
                                    str9 = str8;
                                    R(13, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        String str111118 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111118;
                                        Function0 function111110 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111110;
                                        str3 = str9;
                                        str = null;
                                    } else {
                                        if (jVar != null) {
                                            observableField = jVar.f40951f;
                                        } else {
                                            observableField = null;
                                        }
                                        R(14, observableField);
                                        if (observableField != null) {
                                            str = (String) observableField.e();
                                            String str111119 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str111119;
                                            Function0 function111111 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function111111;
                                            str3 = str9;
                                        } else {
                                            String str1111110 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str1111110;
                                            Function0 function111112 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function111112;
                                            str3 = str9;
                                            str = null;
                                        }
                                    }
                                } else {
                                    str9 = str8;
                                }
                                if ((j3 & j4) == 0) {
                                    String str1111111 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111;
                                    Function0 function111113 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111113;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str1111112 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111112;
                                        Function0 function111114 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111114;
                                        str3 = str9;
                                    } else {
                                        String str1111113 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111113;
                                        Function0 function111115 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111115;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                j3 = j2;
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str1111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111114;
                                    Function0 function111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111116;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str1111115 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111115;
                                        Function0 function111117 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111117;
                                        str3 = str9;
                                    } else {
                                        String str1111116 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111116;
                                        Function0 function111118 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111118;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str1111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111117;
                                Function0 function111119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111119;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111118;
                                    Function0 function1111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111110;
                                    str3 = str9;
                                } else {
                                    String str1111119 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111119;
                                    Function0 function1111111 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j8 = 99328;
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str11111110 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111110;
                                    Function0 function1111112 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111112;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str11111111 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111111;
                                        Function0 function1111113 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1111113;
                                        str3 = str9;
                                    } else {
                                        String str11111112 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111112;
                                        Function0 function1111114 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1111114;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str11111113 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111113;
                                Function0 function1111115 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111115;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111114;
                                    Function0 function1111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111116;
                                    str3 = str9;
                                } else {
                                    String str11111115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111115;
                                    Function0 function1111117 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111117;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str11111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111116;
                                Function0 function1111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111118;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111117 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111117;
                                    Function0 function1111119 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111119;
                                    str3 = str9;
                                } else {
                                    String str11111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111118;
                                    Function0 function11111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111110;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str11111119 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111119;
                            Function0 function11111111 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111110;
                                Function0 function11111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111112;
                                str3 = str9;
                            } else {
                                String str111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111;
                                Function0 function11111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111113;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j7 = 100352;
                    }
                    if ((j2 & 98560) == 0) {
                        function1 = null;
                    } else {
                        if (jVar != null) {
                            observableField4 = jVar.f40955j;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            function1 = (Function0) observableField4.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & 98816) != 0) {
                        if (jVar != null) {
                            observableInt2 = jVar.f40949d;
                        } else {
                            observableInt2 = null;
                        }
                        j8 = 99328;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str111111112 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111112;
                                    Function0 function11111114 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111114;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str111111113 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111113;
                                        Function0 function11111115 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111115;
                                        str3 = str9;
                                    } else {
                                        String str111111114 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111114;
                                        Function0 function11111116 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111116;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str111111115 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111115;
                                Function0 function11111117 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111117;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111116 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111116;
                                    Function0 function11111118 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111118;
                                    str3 = str9;
                                } else {
                                    String str111111117 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111117;
                                    Function0 function11111119 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111119;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str111111118 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111118;
                                Function0 function111111110 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111110;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111119 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111119;
                                    Function0 function111111111 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111;
                                    str3 = str9;
                                } else {
                                    String str1111111110 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111110;
                                    Function0 function111111112 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111112;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111111 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111;
                            Function0 function111111113 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111113;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111112;
                                Function0 function111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111114;
                                str3 = str9;
                            } else {
                                String str1111111113 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111113;
                                Function0 function111111115 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111115;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j8 = 99328;
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str1111111114 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111114;
                                Function0 function111111116 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111116;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111111115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111115;
                                    Function0 function111111117 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111117;
                                    str3 = str9;
                                } else {
                                    String str1111111116 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111116;
                                    Function0 function111111118 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111118;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111117 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111117;
                            Function0 function111111119 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111119;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111118 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111118;
                                Function0 function1111111110 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111110;
                                str3 = str9;
                            } else {
                                String str1111111119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111119;
                                Function0 function1111111111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111110 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111110;
                            Function0 function1111111112 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111112;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str11111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111;
                                Function0 function1111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111113;
                                str3 = str9;
                            } else {
                                String str11111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111112;
                                Function0 function1111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111114;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str11111111113 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111113;
                        Function0 function1111111115 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111115;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str11111111114 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111114;
                            Function0 function1111111116 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111116;
                            str3 = str9;
                        } else {
                            String str11111111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111115;
                            Function0 function1111111117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111117;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j5 = 106496;
                }
                if ((j2 & 98304) != 0) {
                    aVar3 = null;
                    aVar4 = null;
                } else {
                    aVar3 = null;
                    aVar4 = null;
                }
                if ((j2 & 98368) != 0) {
                    j6 = 102400;
                    if (jVar != null) {
                        observableInt4 = jVar.P;
                    } else {
                        observableInt4 = null;
                    }
                    R(6, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j2 & 98432) != 0) {
                        if (jVar != null) {
                            observableInt3 = jVar.b;
                        } else {
                            observableInt3 = null;
                        }
                        j7 = 100352;
                        R(7, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & 98560) == 0) {
                            function1 = null;
                        } else {
                            if (jVar != null) {
                                observableField4 = jVar.f40955j;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                function1 = (Function0) observableField4.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & 98816) != 0) {
                            if (jVar != null) {
                                observableInt2 = jVar.f40949d;
                            } else {
                                observableInt2 = null;
                            }
                            j8 = 99328;
                            R(9, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j8) != 0) {
                                if (jVar != null) {
                                    observableInt = jVar.S;
                                } else {
                                    observableInt = null;
                                }
                                j3 = j2;
                                R(10, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j7) == 0) {
                                    str8 = null;
                                } else {
                                    if (jVar != null) {
                                        observableField3 = jVar.f40956k;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(11, observableField3);
                                    if (observableField3 != null) {
                                        str8 = (String) observableField3.e();
                                    } else {
                                        str8 = null;
                                    }
                                }
                                if ((j3 & j6) != 0) {
                                    if (jVar != null) {
                                        observableArrayList2 = jVar.L;
                                    } else {
                                        observableArrayList2 = null;
                                    }
                                    T(12, observableArrayList2);
                                } else {
                                    observableArrayList2 = null;
                                }
                                if ((j3 & j5) != 0) {
                                    if (jVar != null) {
                                        observableField2 = jVar.f40950e;
                                    } else {
                                        observableField2 = null;
                                    }
                                    str9 = str8;
                                    R(13, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        String str11111111116 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111111116;
                                        Function0 function1111111118 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1111111118;
                                        str3 = str9;
                                        str = null;
                                    } else {
                                        if (jVar != null) {
                                            observableField = jVar.f40951f;
                                        } else {
                                            observableField = null;
                                        }
                                        R(14, observableField);
                                        if (observableField != null) {
                                            str = (String) observableField.e();
                                            String str11111111117 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str11111111117;
                                            Function0 function1111111119 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function1111111119;
                                            str3 = str9;
                                        } else {
                                            String str11111111118 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str11111111118;
                                            Function0 function11111111110 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function11111111110;
                                            str3 = str9;
                                            str = null;
                                        }
                                    }
                                } else {
                                    str9 = str8;
                                }
                                if ((j3 & j4) == 0) {
                                    String str11111111119 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111119;
                                    Function0 function11111111111 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str111111111110 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111110;
                                        Function0 function11111111112 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111111112;
                                        str3 = str9;
                                    } else {
                                        String str111111111111 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111111;
                                        Function0 function11111111113 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111111113;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                j3 = j2;
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str111111111112 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111112;
                                    Function0 function11111111114 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111114;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str111111111113 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111113;
                                        Function0 function11111111115 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111111115;
                                        str3 = str9;
                                    } else {
                                        String str111111111114 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111114;
                                        Function0 function11111111116 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111111116;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str111111111115 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111115;
                                Function0 function11111111117 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111117;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111111116 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111116;
                                    Function0 function11111111118 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111118;
                                    str3 = str9;
                                } else {
                                    String str111111111117 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111117;
                                    Function0 function11111111119 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111119;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j8 = 99328;
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str111111111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111118;
                                    Function0 function111111111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111110;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str111111111119 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111119;
                                        Function0 function111111111111 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111111;
                                        str3 = str9;
                                    } else {
                                        String str1111111111110 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111111111110;
                                        Function0 function111111111112 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111112;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str1111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111;
                                Function0 function111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111113;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111111111112 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111112;
                                    Function0 function111111111114 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111114;
                                    str3 = str9;
                                } else {
                                    String str1111111111113 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111113;
                                    Function0 function111111111115 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111115;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str1111111111114 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111114;
                                Function0 function111111111116 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111116;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111111111115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111115;
                                    Function0 function111111111117 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111117;
                                    str3 = str9;
                                } else {
                                    String str1111111111116 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111116;
                                    Function0 function111111111118 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111118;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111111117 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111117;
                            Function0 function111111111119 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111119;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111111118 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111118;
                                Function0 function1111111111110 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111110;
                                str3 = str9;
                            } else {
                                String str1111111111119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111119;
                                Function0 function1111111111111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j7 = 100352;
                    }
                    if ((j2 & 98560) == 0) {
                        function1 = null;
                    } else {
                        if (jVar != null) {
                            observableField4 = jVar.f40955j;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            function1 = (Function0) observableField4.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & 98816) != 0) {
                        if (jVar != null) {
                            observableInt2 = jVar.f40949d;
                        } else {
                            observableInt2 = null;
                        }
                        j8 = 99328;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str11111111111110 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111110;
                                    Function0 function1111111111112 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111112;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str11111111111111 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111111111111;
                                        Function0 function1111111111113 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1111111111113;
                                        str3 = str9;
                                    } else {
                                        String str11111111111112 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111111111112;
                                        Function0 function1111111111114 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1111111111114;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111113 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111113;
                                Function0 function1111111111115 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111115;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111111111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111114;
                                    Function0 function1111111111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111116;
                                    str3 = str9;
                                } else {
                                    String str11111111111115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111115;
                                    Function0 function1111111111117 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111117;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111116;
                                Function0 function1111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111118;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111111111117 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111117;
                                    Function0 function1111111111119 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111119;
                                    str3 = str9;
                                } else {
                                    String str11111111111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111118;
                                    Function0 function11111111111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111110;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111119 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111119;
                            Function0 function11111111111111 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111110;
                                Function0 function11111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111112;
                                str3 = str9;
                            } else {
                                String str111111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111;
                                Function0 function11111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111113;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j8 = 99328;
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str111111111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111112;
                                Function0 function11111111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111114;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111111111113 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111113;
                                    Function0 function11111111111115 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111115;
                                    str3 = str9;
                                } else {
                                    String str111111111111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111114;
                                    Function0 function11111111111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111116;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111115;
                            Function0 function11111111111117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111117;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111116;
                                Function0 function11111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111118;
                                str3 = str9;
                            } else {
                                String str111111111111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111117;
                                Function0 function11111111111119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111119;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111118 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111118;
                            Function0 function111111111111110 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111110;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111119;
                                Function0 function111111111111111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111;
                                str3 = str9;
                            } else {
                                String str1111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111110;
                                Function0 function111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111112;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str1111111111111111 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111;
                        Function0 function111111111111113 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111113;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str1111111111111112 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111112;
                            Function0 function111111111111114 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111114;
                            str3 = str9;
                        } else {
                            String str1111111111111113 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111113;
                            Function0 function111111111111115 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111115;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j6 = 102400;
                }
                if ((j2 & 98432) != 0) {
                    if (jVar != null) {
                        observableInt3 = jVar.b;
                    } else {
                        observableInt3 = null;
                    }
                    j7 = 100352;
                    R(7, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & 98560) == 0) {
                        function1 = null;
                    } else {
                        if (jVar != null) {
                            observableField4 = jVar.f40955j;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            function1 = (Function0) observableField4.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & 98816) != 0) {
                        if (jVar != null) {
                            observableInt2 = jVar.f40949d;
                        } else {
                            observableInt2 = null;
                        }
                        j8 = 99328;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str1111111111111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111114;
                                    Function0 function111111111111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111116;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str1111111111111115 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111111111111115;
                                        Function0 function111111111111117 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111111117;
                                        str3 = str9;
                                    } else {
                                        String str1111111111111116 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111111111111116;
                                        Function0 function111111111111118 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111111118;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str1111111111111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111117;
                                Function0 function111111111111119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111119;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111111111111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111118;
                                    Function0 function1111111111111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111110;
                                    str3 = str9;
                                } else {
                                    String str1111111111111119 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111119;
                                    Function0 function1111111111111111 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111110;
                                Function0 function1111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111112;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111111111111111 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111;
                                    Function0 function1111111111111113 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111113;
                                    str3 = str9;
                                } else {
                                    String str11111111111111112 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111112;
                                    Function0 function1111111111111114 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111114;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111113 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111113;
                            Function0 function1111111111111115 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111115;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str11111111111111114 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111114;
                                Function0 function1111111111111116 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111116;
                                str3 = str9;
                            } else {
                                String str11111111111111115 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111115;
                                Function0 function1111111111111117 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111117;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j8 = 99328;
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111116;
                                Function0 function1111111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111118;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111111111111117 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111117;
                                    Function0 function1111111111111119 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111119;
                                    str3 = str9;
                                } else {
                                    String str11111111111111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111118;
                                    Function0 function11111111111111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111110;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111119 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111119;
                            Function0 function11111111111111111 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111110;
                                Function0 function11111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111112;
                                str3 = str9;
                            } else {
                                String str111111111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111;
                                Function0 function11111111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111113;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111111112 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111112;
                            Function0 function11111111111111114 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111114;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111113 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111113;
                                Function0 function11111111111111115 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111115;
                                str3 = str9;
                            } else {
                                String str111111111111111114 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111114;
                                Function0 function11111111111111116 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111116;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str111111111111111115 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111115;
                        Function0 function11111111111111117 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111117;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str111111111111111116 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111116;
                            Function0 function11111111111111118 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111118;
                            str3 = str9;
                        } else {
                            String str111111111111111117 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111117;
                            Function0 function11111111111111119 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111119;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j7 = 100352;
                }
                if ((j2 & 98560) == 0) {
                    function1 = null;
                } else {
                    if (jVar != null) {
                        observableField4 = jVar.f40955j;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        function1 = (Function0) observableField4.e();
                    } else {
                        function1 = null;
                    }
                }
                if ((j2 & 98816) != 0) {
                    if (jVar != null) {
                        observableInt2 = jVar.f40949d;
                    } else {
                        observableInt2 = null;
                    }
                    j8 = 99328;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str111111111111111118 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111118;
                                Function0 function111111111111111110 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111110;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111111111111119 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111119;
                                    Function0 function111111111111111111 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111;
                                    str3 = str9;
                                } else {
                                    String str1111111111111111110 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111110;
                                    Function0 function111111111111111112 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111112;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111111111111111 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111;
                            Function0 function111111111111111113 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111113;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111111111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111112;
                                Function0 function111111111111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111114;
                                str3 = str9;
                            } else {
                                String str1111111111111111113 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111113;
                                Function0 function111111111111111115 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111115;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111111111111114 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111114;
                            Function0 function111111111111111116 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111116;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111111111111115 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111115;
                                Function0 function111111111111111117 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111117;
                                str3 = str9;
                            } else {
                                String str1111111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111116;
                                Function0 function111111111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111118;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str1111111111111111117 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111117;
                        Function0 function111111111111111119 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111111119;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str1111111111111111118 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111118;
                            Function0 function1111111111111111110 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111110;
                            str3 = str9;
                        } else {
                            String str1111111111111111119 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111119;
                            Function0 function1111111111111111111 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j8 = 99328;
                }
                if ((j2 & j8) != 0) {
                    if (jVar != null) {
                        observableInt = jVar.S;
                    } else {
                        observableInt = null;
                    }
                    j3 = j2;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111111110 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111110;
                            Function0 function1111111111111111112 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111112;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str11111111111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111;
                                Function0 function1111111111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111113;
                                str3 = str9;
                            } else {
                                String str11111111111111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111112;
                                Function0 function1111111111111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111114;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str11111111111111111113 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111113;
                        Function0 function1111111111111111115 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111115;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str11111111111111111114 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111114;
                            Function0 function1111111111111111116 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111116;
                            str3 = str9;
                        } else {
                            String str11111111111111111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111115;
                            Function0 function1111111111111111117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111117;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) == 0) {
                    str8 = null;
                } else {
                    if (jVar != null) {
                        observableField3 = jVar.f40956k;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (jVar != null) {
                        observableArrayList2 = jVar.L;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(12, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j3 & j5) != 0) {
                    if (jVar != null) {
                        observableField2 = jVar.f40950e;
                    } else {
                        observableField2 = null;
                    }
                    str9 = str8;
                    R(13, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        String str11111111111111111116 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111116;
                        Function0 function1111111111111111118 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111118;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str11111111111111111117 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111117;
                            Function0 function1111111111111111119 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111119;
                            str3 = str9;
                        } else {
                            String str11111111111111111118 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111118;
                            Function0 function11111111111111111110 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111110;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    str9 = str8;
                }
                if ((j3 & j4) == 0) {
                    String str11111111111111111119 = str6;
                    str4 = str7;
                    i2 = i9;
                    aVar2 = aVar4;
                    str5 = str11111111111111111119;
                    Function0 function11111111111111111111 = function1;
                    aVar = aVar3;
                    observableArrayList = observableArrayList2;
                    function0 = function11111111111111111111;
                    str3 = str9;
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.f40951f;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        String str111111111111111111110 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111110;
                        Function0 function11111111111111111112 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111112;
                        str3 = str9;
                    } else {
                        String str111111111111111111111 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111;
                        Function0 function11111111111111111113 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111113;
                        str3 = str9;
                        str = null;
                    }
                }
            } else {
                j4 = 114688;
            }
            if ((j2 & 98320) == 0) {
                i4 = 0;
            } else {
                if (jVar != null) {
                    observableInt6 = jVar.Q;
                } else {
                    observableInt6 = null;
                }
                R(4, observableInt6);
                if (observableInt6 != null) {
                    i4 = observableInt6.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 98336) != 0) {
                if (jVar != null) {
                    observableInt5 = jVar.O;
                } else {
                    observableInt5 = null;
                }
                j5 = 106496;
                R(5, observableInt5);
                if (observableInt5 != null) {
                }
                if ((j2 & 98304) != 0) {
                    aVar3 = null;
                    aVar4 = null;
                } else {
                    aVar3 = null;
                    aVar4 = null;
                }
                if ((j2 & 98368) != 0) {
                    j6 = 102400;
                    if (jVar != null) {
                        observableInt4 = jVar.P;
                    } else {
                        observableInt4 = null;
                    }
                    R(6, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j2 & 98432) != 0) {
                        if (jVar != null) {
                            observableInt3 = jVar.b;
                        } else {
                            observableInt3 = null;
                        }
                        j7 = 100352;
                        R(7, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & 98560) == 0) {
                            function1 = null;
                        } else {
                            if (jVar != null) {
                                observableField4 = jVar.f40955j;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                function1 = (Function0) observableField4.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & 98816) != 0) {
                            if (jVar != null) {
                                observableInt2 = jVar.f40949d;
                            } else {
                                observableInt2 = null;
                            }
                            j8 = 99328;
                            R(9, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j8) != 0) {
                                if (jVar != null) {
                                    observableInt = jVar.S;
                                } else {
                                    observableInt = null;
                                }
                                j3 = j2;
                                R(10, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j7) == 0) {
                                    str8 = null;
                                } else {
                                    if (jVar != null) {
                                        observableField3 = jVar.f40956k;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(11, observableField3);
                                    if (observableField3 != null) {
                                        str8 = (String) observableField3.e();
                                    } else {
                                        str8 = null;
                                    }
                                }
                                if ((j3 & j6) != 0) {
                                    if (jVar != null) {
                                        observableArrayList2 = jVar.L;
                                    } else {
                                        observableArrayList2 = null;
                                    }
                                    T(12, observableArrayList2);
                                } else {
                                    observableArrayList2 = null;
                                }
                                if ((j3 & j5) != 0) {
                                    if (jVar != null) {
                                        observableField2 = jVar.f40950e;
                                    } else {
                                        observableField2 = null;
                                    }
                                    str9 = str8;
                                    R(13, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        String str111111111111111111112 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111111111111112;
                                        Function0 function11111111111111111114 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111111111111111114;
                                        str3 = str9;
                                        str = null;
                                    } else {
                                        if (jVar != null) {
                                            observableField = jVar.f40951f;
                                        } else {
                                            observableField = null;
                                        }
                                        R(14, observableField);
                                        if (observableField != null) {
                                            str = (String) observableField.e();
                                            String str111111111111111111113 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str111111111111111111113;
                                            Function0 function11111111111111111115 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function11111111111111111115;
                                            str3 = str9;
                                        } else {
                                            String str111111111111111111114 = str6;
                                            str4 = str7;
                                            i2 = i9;
                                            aVar2 = aVar4;
                                            str5 = str111111111111111111114;
                                            Function0 function11111111111111111116 = function1;
                                            aVar = aVar3;
                                            observableArrayList = observableArrayList2;
                                            function0 = function11111111111111111116;
                                            str3 = str9;
                                            str = null;
                                        }
                                    }
                                } else {
                                    str9 = str8;
                                }
                                if ((j3 & j4) == 0) {
                                    String str111111111111111111115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111115;
                                    Function0 function11111111111111111117 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111117;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str111111111111111111116 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111111111111116;
                                        Function0 function11111111111111111118 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111111111111111118;
                                        str3 = str9;
                                    } else {
                                        String str111111111111111111117 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111111111111117;
                                        Function0 function11111111111111111119 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111111111111111119;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                j3 = j2;
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str111111111111111111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111118;
                                    Function0 function111111111111111111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111110;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str111111111111111111119 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111111111111119;
                                        Function0 function111111111111111111111 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111111111111111;
                                        str3 = str9;
                                    } else {
                                        String str1111111111111111111110 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111111111111111111110;
                                        Function0 function111111111111111111112 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111111111111112;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str1111111111111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111;
                                Function0 function111111111111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111113;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111111111111111111112 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111112;
                                    Function0 function111111111111111111114 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111114;
                                    str3 = str9;
                                } else {
                                    String str1111111111111111111113 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111113;
                                    Function0 function111111111111111111115 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111115;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j8 = 99328;
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str1111111111111111111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111114;
                                    Function0 function111111111111111111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111116;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str1111111111111111111115 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111111111111111111115;
                                        Function0 function111111111111111111117 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111111111111117;
                                        str3 = str9;
                                    } else {
                                        String str1111111111111111111116 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111111111111111111116;
                                        Function0 function111111111111111111118 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111111111111118;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str1111111111111111111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111117;
                                Function0 function111111111111111111119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111119;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111111111111111111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111118;
                                    Function0 function1111111111111111111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111110;
                                    str3 = str9;
                                } else {
                                    String str1111111111111111111119 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111119;
                                    Function0 function1111111111111111111111 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111111;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111110;
                                Function0 function1111111111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111112;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111111111111111111111 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111;
                                    Function0 function1111111111111111111113 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111113;
                                    str3 = str9;
                                } else {
                                    String str11111111111111111111112 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111112;
                                    Function0 function1111111111111111111114 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111114;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111111111113 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111113;
                            Function0 function1111111111111111111115 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111115;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str11111111111111111111114 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111114;
                                Function0 function1111111111111111111116 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111116;
                                str3 = str9;
                            } else {
                                String str11111111111111111111115 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111115;
                                Function0 function1111111111111111111117 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111117;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j7 = 100352;
                    }
                    if ((j2 & 98560) == 0) {
                        function1 = null;
                    } else {
                        if (jVar != null) {
                            observableField4 = jVar.f40955j;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            function1 = (Function0) observableField4.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & 98816) != 0) {
                        if (jVar != null) {
                            observableInt2 = jVar.f40949d;
                        } else {
                            observableInt2 = null;
                        }
                        j8 = 99328;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str11111111111111111111116 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111116;
                                    Function0 function1111111111111111111118 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111118;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str11111111111111111111117 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111111111111111111117;
                                        Function0 function1111111111111111111119 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1111111111111111111119;
                                        str3 = str9;
                                    } else {
                                        String str11111111111111111111118 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111111111111111111118;
                                        Function0 function11111111111111111111110 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function11111111111111111111110;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111111111111119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111119;
                                Function0 function11111111111111111111111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111111111111111111110 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111110;
                                    Function0 function11111111111111111111112 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111112;
                                    str3 = str9;
                                } else {
                                    String str111111111111111111111111 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111111;
                                    Function0 function11111111111111111111113 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111113;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str111111111111111111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111112;
                                Function0 function11111111111111111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111114;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111111111111111111113 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111113;
                                    Function0 function11111111111111111111115 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111115;
                                    str3 = str9;
                                } else {
                                    String str111111111111111111111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111114;
                                    Function0 function11111111111111111111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111116;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111111111111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111115;
                            Function0 function11111111111111111111117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111117;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111116;
                                Function0 function11111111111111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111118;
                                str3 = str9;
                            } else {
                                String str111111111111111111111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111117;
                                Function0 function11111111111111111111119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111119;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j8 = 99328;
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str111111111111111111111118 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111118;
                                Function0 function111111111111111111111110 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111110;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111111111111111111119 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111119;
                                    Function0 function111111111111111111111111 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111111111;
                                    str3 = str9;
                                } else {
                                    String str1111111111111111111111110 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111111110;
                                    Function0 function111111111111111111111112 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111111112;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111111111111111111111 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111;
                            Function0 function111111111111111111111113 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111113;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111111111111111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111112;
                                Function0 function111111111111111111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111114;
                                str3 = str9;
                            } else {
                                String str1111111111111111111111113 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111113;
                                Function0 function111111111111111111111115 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111115;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111111111111111111114 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111114;
                            Function0 function111111111111111111111116 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111116;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111111111111111111115 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111115;
                                Function0 function111111111111111111111117 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111117;
                                str3 = str9;
                            } else {
                                String str1111111111111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111116;
                                Function0 function111111111111111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111118;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str1111111111111111111111117 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111111111117;
                        Function0 function111111111111111111111119 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111111111111119;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str1111111111111111111111118 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111118;
                            Function0 function1111111111111111111111110 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111110;
                            str3 = str9;
                        } else {
                            String str1111111111111111111111119 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111119;
                            Function0 function1111111111111111111111111 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j6 = 102400;
                }
                if ((j2 & 98432) != 0) {
                    if (jVar != null) {
                        observableInt3 = jVar.b;
                    } else {
                        observableInt3 = null;
                    }
                    j7 = 100352;
                    R(7, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & 98560) == 0) {
                        function1 = null;
                    } else {
                        if (jVar != null) {
                            observableField4 = jVar.f40955j;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            function1 = (Function0) observableField4.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & 98816) != 0) {
                        if (jVar != null) {
                            observableInt2 = jVar.f40949d;
                        } else {
                            observableInt2 = null;
                        }
                        j8 = 99328;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str11111111111111111111111110 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111110;
                                    Function0 function1111111111111111111111112 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111111112;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str11111111111111111111111111 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111111111111111111111111;
                                        Function0 function1111111111111111111111113 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1111111111111111111111113;
                                        str3 = str9;
                                    } else {
                                        String str11111111111111111111111112 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str11111111111111111111111112;
                                        Function0 function1111111111111111111111114 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function1111111111111111111111114;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111111111111111113 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111113;
                                Function0 function1111111111111111111111115 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111115;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111111111111111111111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111114;
                                    Function0 function1111111111111111111111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111111116;
                                    str3 = str9;
                                } else {
                                    String str11111111111111111111111115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111115;
                                    Function0 function1111111111111111111111117 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111111117;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111116;
                                Function0 function1111111111111111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111118;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111111111111111111111117 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111117;
                                    Function0 function1111111111111111111111119 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111111119;
                                    str3 = str9;
                                } else {
                                    String str11111111111111111111111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111118;
                                    Function0 function11111111111111111111111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111111110;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111111111111119 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111119;
                            Function0 function11111111111111111111111111 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111110;
                                Function0 function11111111111111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111112;
                                str3 = str9;
                            } else {
                                String str111111111111111111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111;
                                Function0 function11111111111111111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111113;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j8 = 99328;
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str111111111111111111111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111112;
                                Function0 function11111111111111111111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111114;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111111111111111111111113 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111111113;
                                    Function0 function11111111111111111111111115 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111111115;
                                    str3 = str9;
                                } else {
                                    String str111111111111111111111111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111111114;
                                    Function0 function11111111111111111111111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111111116;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111111111111111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111115;
                            Function0 function11111111111111111111111117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111117;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111116;
                                Function0 function11111111111111111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111118;
                                str3 = str9;
                            } else {
                                String str111111111111111111111111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111117;
                                Function0 function11111111111111111111111119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111119;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111111111111111118 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111118;
                            Function0 function111111111111111111111111110 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111110;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111111111111119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111119;
                                Function0 function111111111111111111111111111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111111;
                                str3 = str9;
                            } else {
                                String str1111111111111111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111110;
                                Function0 function111111111111111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111112;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str1111111111111111111111111111 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111111111111111;
                        Function0 function111111111111111111111111113 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111111111111111113;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str1111111111111111111111111112 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111112;
                            Function0 function111111111111111111111111114 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111114;
                            str3 = str9;
                        } else {
                            String str1111111111111111111111111113 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111113;
                            Function0 function111111111111111111111111115 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111115;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j7 = 100352;
                }
                if ((j2 & 98560) == 0) {
                    function1 = null;
                } else {
                    if (jVar != null) {
                        observableField4 = jVar.f40955j;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        function1 = (Function0) observableField4.e();
                    } else {
                        function1 = null;
                    }
                }
                if ((j2 & 98816) != 0) {
                    if (jVar != null) {
                        observableInt2 = jVar.f40949d;
                    } else {
                        observableInt2 = null;
                    }
                    j8 = 99328;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str1111111111111111111111111114 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111114;
                                Function0 function111111111111111111111111116 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111116;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111111111111111111111111115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111111111115;
                                    Function0 function111111111111111111111111117 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111111111117;
                                    str3 = str9;
                                } else {
                                    String str1111111111111111111111111116 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111111111116;
                                    Function0 function111111111111111111111111118 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111111111118;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111111111111111111111117 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111117;
                            Function0 function111111111111111111111111119 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111119;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111111111111111111111118 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111118;
                                Function0 function1111111111111111111111111110 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111110;
                                str3 = str9;
                            } else {
                                String str1111111111111111111111111119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111119;
                                Function0 function1111111111111111111111111111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111111111111111110 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111110;
                            Function0 function1111111111111111111111111112 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111112;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str11111111111111111111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111111;
                                Function0 function1111111111111111111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111113;
                                str3 = str9;
                            } else {
                                String str11111111111111111111111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111112;
                                Function0 function1111111111111111111111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111114;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str11111111111111111111111111113 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111111111111113;
                        Function0 function1111111111111111111111111115 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111111111111115;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str11111111111111111111111111114 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111114;
                            Function0 function1111111111111111111111111116 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111116;
                            str3 = str9;
                        } else {
                            String str11111111111111111111111111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111115;
                            Function0 function1111111111111111111111111117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111117;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j8 = 99328;
                }
                if ((j2 & j8) != 0) {
                    if (jVar != null) {
                        observableInt = jVar.S;
                    } else {
                        observableInt = null;
                    }
                    j3 = j2;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111111111111111116 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111116;
                            Function0 function1111111111111111111111111118 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111118;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str11111111111111111111111111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111117;
                                Function0 function1111111111111111111111111119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111119;
                                str3 = str9;
                            } else {
                                String str11111111111111111111111111118 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111118;
                                Function0 function11111111111111111111111111110 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111111110;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str11111111111111111111111111119 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111111111111119;
                        Function0 function11111111111111111111111111111 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111111;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str111111111111111111111111111110 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111110;
                            Function0 function11111111111111111111111111112 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111112;
                            str3 = str9;
                        } else {
                            String str111111111111111111111111111111 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111;
                            Function0 function11111111111111111111111111113 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111113;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) == 0) {
                    str8 = null;
                } else {
                    if (jVar != null) {
                        observableField3 = jVar.f40956k;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (jVar != null) {
                        observableArrayList2 = jVar.L;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(12, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j3 & j5) != 0) {
                    if (jVar != null) {
                        observableField2 = jVar.f40950e;
                    } else {
                        observableField2 = null;
                    }
                    str9 = str8;
                    R(13, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        String str111111111111111111111111111112 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111112;
                        Function0 function11111111111111111111111111114 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111114;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str111111111111111111111111111113 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111113;
                            Function0 function11111111111111111111111111115 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111115;
                            str3 = str9;
                        } else {
                            String str111111111111111111111111111114 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111114;
                            Function0 function11111111111111111111111111116 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111116;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    str9 = str8;
                }
                if ((j3 & j4) == 0) {
                    String str111111111111111111111111111115 = str6;
                    str4 = str7;
                    i2 = i9;
                    aVar2 = aVar4;
                    str5 = str111111111111111111111111111115;
                    Function0 function11111111111111111111111111117 = function1;
                    aVar = aVar3;
                    observableArrayList = observableArrayList2;
                    function0 = function11111111111111111111111111117;
                    str3 = str9;
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.f40951f;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        String str111111111111111111111111111116 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111116;
                        Function0 function11111111111111111111111111118 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111118;
                        str3 = str9;
                    } else {
                        String str111111111111111111111111111117 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111117;
                        Function0 function11111111111111111111111111119 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111119;
                        str3 = str9;
                        str = null;
                    }
                }
            } else {
                j5 = 106496;
            }
            if ((j2 & 98304) != 0) {
                aVar3 = null;
                aVar4 = null;
            } else {
                aVar3 = null;
                aVar4 = null;
            }
            if ((j2 & 98368) != 0) {
                j6 = 102400;
                if (jVar != null) {
                    observableInt4 = jVar.P;
                } else {
                    observableInt4 = null;
                }
                R(6, observableInt4);
                if (observableInt4 != null) {
                }
                if ((j2 & 98432) != 0) {
                    if (jVar != null) {
                        observableInt3 = jVar.b;
                    } else {
                        observableInt3 = null;
                    }
                    j7 = 100352;
                    R(7, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & 98560) == 0) {
                        function1 = null;
                    } else {
                        if (jVar != null) {
                            observableField4 = jVar.f40955j;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            function1 = (Function0) observableField4.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & 98816) != 0) {
                        if (jVar != null) {
                            observableInt2 = jVar.f40949d;
                        } else {
                            observableInt2 = null;
                        }
                        j8 = 99328;
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j8) != 0) {
                            if (jVar != null) {
                                observableInt = jVar.S;
                            } else {
                                observableInt = null;
                            }
                            j3 = j2;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j7) == 0) {
                                str8 = null;
                            } else {
                                if (jVar != null) {
                                    observableField3 = jVar.f40956k;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str8 = (String) observableField3.e();
                                } else {
                                    str8 = null;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (jVar != null) {
                                    observableArrayList2 = jVar.L;
                                } else {
                                    observableArrayList2 = null;
                                }
                                T(12, observableArrayList2);
                            } else {
                                observableArrayList2 = null;
                            }
                            if ((j3 & j5) != 0) {
                                if (jVar != null) {
                                    observableField2 = jVar.f40950e;
                                } else {
                                    observableField2 = null;
                                }
                                str9 = str8;
                                R(13, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    String str111111111111111111111111111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111111111118;
                                    Function0 function111111111111111111111111111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111111111111110;
                                    str3 = str9;
                                    str = null;
                                } else {
                                    if (jVar != null) {
                                        observableField = jVar.f40951f;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    if (observableField != null) {
                                        str = (String) observableField.e();
                                        String str111111111111111111111111111119 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str111111111111111111111111111119;
                                        Function0 function111111111111111111111111111111 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111111111111111111111111;
                                        str3 = str9;
                                    } else {
                                        String str1111111111111111111111111111110 = str6;
                                        str4 = str7;
                                        i2 = i9;
                                        aVar2 = aVar4;
                                        str5 = str1111111111111111111111111111110;
                                        Function0 function111111111111111111111111111112 = function1;
                                        aVar = aVar3;
                                        observableArrayList = observableArrayList2;
                                        function0 = function111111111111111111111111111112;
                                        str3 = str9;
                                        str = null;
                                    }
                                }
                            } else {
                                str9 = str8;
                            }
                            if ((j3 & j4) == 0) {
                                String str1111111111111111111111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111111111;
                                Function0 function111111111111111111111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111111113;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111111111111111111111111111112 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111111111111112;
                                    Function0 function111111111111111111111111111114 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111111111111114;
                                    str3 = str9;
                                } else {
                                    String str1111111111111111111111111111113 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111111111111113;
                                    Function0 function111111111111111111111111111115 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111111111111115;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str1111111111111111111111111111114 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111111114;
                                Function0 function111111111111111111111111111116 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111111116;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str1111111111111111111111111111115 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111111111111115;
                                    Function0 function111111111111111111111111111117 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111111111111117;
                                    str3 = str9;
                                } else {
                                    String str1111111111111111111111111111116 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str1111111111111111111111111111116;
                                    Function0 function111111111111111111111111111118 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function111111111111111111111111111118;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111111111111111111111111117 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111117;
                            Function0 function111111111111111111111111111119 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111119;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111111111111111111111111118 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111111118;
                                Function0 function1111111111111111111111111111110 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111110;
                                str3 = str9;
                            } else {
                                String str1111111111111111111111111111119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111111119;
                                Function0 function1111111111111111111111111111111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111111;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j8 = 99328;
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111111111111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111111110;
                                Function0 function1111111111111111111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111112;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111111111111111111111111111111 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111111111111;
                                    Function0 function1111111111111111111111111111113 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111111111111113;
                                    str3 = str9;
                                } else {
                                    String str11111111111111111111111111111112 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111111111112;
                                    Function0 function1111111111111111111111111111114 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111111111111114;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111111111111111111113 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111113;
                            Function0 function1111111111111111111111111111115 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111115;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str11111111111111111111111111111114 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111111114;
                                Function0 function1111111111111111111111111111116 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111116;
                                str3 = str9;
                            } else {
                                String str11111111111111111111111111111115 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111111115;
                                Function0 function1111111111111111111111111111117 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111117;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111111111111111111116 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111116;
                            Function0 function1111111111111111111111111111118 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111118;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str11111111111111111111111111111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111111117;
                                Function0 function1111111111111111111111111111119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111119;
                                str3 = str9;
                            } else {
                                String str11111111111111111111111111111118 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111111118;
                                Function0 function11111111111111111111111111111110 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111111111110;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str11111111111111111111111111111119 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111111111111111119;
                        Function0 function11111111111111111111111111111111 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111111111;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str111111111111111111111111111111110 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111110;
                            Function0 function11111111111111111111111111111112 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111112;
                            str3 = str9;
                        } else {
                            String str111111111111111111111111111111111 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111111;
                            Function0 function11111111111111111111111111111113 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111113;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j7 = 100352;
                }
                if ((j2 & 98560) == 0) {
                    function1 = null;
                } else {
                    if (jVar != null) {
                        observableField4 = jVar.f40955j;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        function1 = (Function0) observableField4.e();
                    } else {
                        function1 = null;
                    }
                }
                if ((j2 & 98816) != 0) {
                    if (jVar != null) {
                        observableInt2 = jVar.f40949d;
                    } else {
                        observableInt2 = null;
                    }
                    j8 = 99328;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str111111111111111111111111111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111111112;
                                Function0 function11111111111111111111111111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111111111114;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str111111111111111111111111111111113 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111111111111113;
                                    Function0 function11111111111111111111111111111115 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111111111111115;
                                    str3 = str9;
                                } else {
                                    String str111111111111111111111111111111114 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str111111111111111111111111111111114;
                                    Function0 function11111111111111111111111111111116 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111111111111116;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111111111111111111111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111115;
                            Function0 function11111111111111111111111111111117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111117;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111111111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111111116;
                                Function0 function11111111111111111111111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111111111118;
                                str3 = str9;
                            } else {
                                String str111111111111111111111111111111117 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111111117;
                                Function0 function11111111111111111111111111111119 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111111111119;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111111111111111111111118 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111118;
                            Function0 function111111111111111111111111111111110 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111111110;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111111111111111111119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111111119;
                                Function0 function111111111111111111111111111111111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111111111111;
                                str3 = str9;
                            } else {
                                String str1111111111111111111111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111111111110;
                                Function0 function111111111111111111111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111111111112;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str1111111111111111111111111111111111 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111111111111111111111;
                        Function0 function111111111111111111111111111111113 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111111111111111111111113;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str1111111111111111111111111111111112 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111111112;
                            Function0 function111111111111111111111111111111114 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111111114;
                            str3 = str9;
                        } else {
                            String str1111111111111111111111111111111113 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111111113;
                            Function0 function111111111111111111111111111111115 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111111115;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j8 = 99328;
                }
                if ((j2 & j8) != 0) {
                    if (jVar != null) {
                        observableInt = jVar.S;
                    } else {
                        observableInt = null;
                    }
                    j3 = j2;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str1111111111111111111111111111111114 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111111114;
                            Function0 function111111111111111111111111111111116 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111111116;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str1111111111111111111111111111111115 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111111111115;
                                Function0 function111111111111111111111111111111117 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111111111117;
                                str3 = str9;
                            } else {
                                String str1111111111111111111111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111111111116;
                                Function0 function111111111111111111111111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111111111118;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str1111111111111111111111111111111117 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111111111111111111117;
                        Function0 function111111111111111111111111111111119 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111111111111111111111119;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str1111111111111111111111111111111118 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111111118;
                            Function0 function1111111111111111111111111111111110 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111111110;
                            str3 = str9;
                        } else {
                            String str1111111111111111111111111111111119 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111111119;
                            Function0 function1111111111111111111111111111111111 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111111111;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) == 0) {
                    str8 = null;
                } else {
                    if (jVar != null) {
                        observableField3 = jVar.f40956k;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (jVar != null) {
                        observableArrayList2 = jVar.L;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(12, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j3 & j5) != 0) {
                    if (jVar != null) {
                        observableField2 = jVar.f40950e;
                    } else {
                        observableField2 = null;
                    }
                    str9 = str8;
                    R(13, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        String str11111111111111111111111111111111110 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111111111111111111110;
                        Function0 function1111111111111111111111111111111112 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111111111111111111112;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str11111111111111111111111111111111111 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111111111;
                            Function0 function1111111111111111111111111111111113 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111111113;
                            str3 = str9;
                        } else {
                            String str11111111111111111111111111111111112 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111111112;
                            Function0 function1111111111111111111111111111111114 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111111114;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    str9 = str8;
                }
                if ((j3 & j4) == 0) {
                    String str11111111111111111111111111111111113 = str6;
                    str4 = str7;
                    i2 = i9;
                    aVar2 = aVar4;
                    str5 = str11111111111111111111111111111111113;
                    Function0 function1111111111111111111111111111111115 = function1;
                    aVar = aVar3;
                    observableArrayList = observableArrayList2;
                    function0 = function1111111111111111111111111111111115;
                    str3 = str9;
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.f40951f;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        String str11111111111111111111111111111111114 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111111111111111111114;
                        Function0 function1111111111111111111111111111111116 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111111111111111111116;
                        str3 = str9;
                    } else {
                        String str11111111111111111111111111111111115 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111111111111111111115;
                        Function0 function1111111111111111111111111111111117 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111111111111111111117;
                        str3 = str9;
                        str = null;
                    }
                }
            } else {
                j6 = 102400;
            }
            if ((j2 & 98432) != 0) {
                if (jVar != null) {
                    observableInt3 = jVar.b;
                } else {
                    observableInt3 = null;
                }
                j7 = 100352;
                R(7, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j2 & 98560) == 0) {
                    function1 = null;
                } else {
                    if (jVar != null) {
                        observableField4 = jVar.f40955j;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        function1 = (Function0) observableField4.e();
                    } else {
                        function1 = null;
                    }
                }
                if ((j2 & 98816) != 0) {
                    if (jVar != null) {
                        observableInt2 = jVar.f40949d;
                    } else {
                        observableInt2 = null;
                    }
                    j8 = 99328;
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j8) != 0) {
                        if (jVar != null) {
                            observableInt = jVar.S;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j7) == 0) {
                            str8 = null;
                        } else {
                            if (jVar != null) {
                                observableField3 = jVar.f40956k;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (jVar != null) {
                                observableArrayList2 = jVar.L;
                            } else {
                                observableArrayList2 = null;
                            }
                            T(12, observableArrayList2);
                        } else {
                            observableArrayList2 = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (jVar != null) {
                                observableField2 = jVar.f40950e;
                            } else {
                                observableField2 = null;
                            }
                            str9 = str8;
                            R(13, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                String str11111111111111111111111111111111116 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111111111116;
                                Function0 function1111111111111111111111111111111118 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111111118;
                                str3 = str9;
                                str = null;
                            } else {
                                if (jVar != null) {
                                    observableField = jVar.f40951f;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    str = (String) observableField.e();
                                    String str11111111111111111111111111111111117 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111111111111117;
                                    Function0 function1111111111111111111111111111111119 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function1111111111111111111111111111111119;
                                    str3 = str9;
                                } else {
                                    String str11111111111111111111111111111111118 = str6;
                                    str4 = str7;
                                    i2 = i9;
                                    aVar2 = aVar4;
                                    str5 = str11111111111111111111111111111111118;
                                    Function0 function11111111111111111111111111111111110 = function1;
                                    aVar = aVar3;
                                    observableArrayList = observableArrayList2;
                                    function0 = function11111111111111111111111111111111110;
                                    str3 = str9;
                                    str = null;
                                }
                            }
                        } else {
                            str9 = str8;
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111111111111111111111119 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111111119;
                            Function0 function11111111111111111111111111111111111 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111111111;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111111111111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111111111110;
                                Function0 function11111111111111111111111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111111111111112;
                                str3 = str9;
                            } else {
                                String str111111111111111111111111111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111111111111;
                                Function0 function11111111111111111111111111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111111111111113;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111111111111111111111111112 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111111112;
                            Function0 function11111111111111111111111111111111114 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111111114;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111111111111111111111113 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111111111113;
                                Function0 function11111111111111111111111111111111115 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111111111111115;
                                str3 = str9;
                            } else {
                                String str111111111111111111111111111111111114 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111111111114;
                                Function0 function11111111111111111111111111111111116 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function11111111111111111111111111111111116;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str111111111111111111111111111111111115 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111111111115;
                        Function0 function11111111111111111111111111111111117 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111111111117;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str111111111111111111111111111111111116 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111111116;
                            Function0 function11111111111111111111111111111111118 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111111118;
                            str3 = str9;
                        } else {
                            String str111111111111111111111111111111111117 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111111117;
                            Function0 function11111111111111111111111111111111119 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111111119;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j8 = 99328;
                }
                if ((j2 & j8) != 0) {
                    if (jVar != null) {
                        observableInt = jVar.S;
                    } else {
                        observableInt = null;
                    }
                    j3 = j2;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str111111111111111111111111111111111118 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111111118;
                            Function0 function111111111111111111111111111111111110 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111111111110;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str111111111111111111111111111111111119 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str111111111111111111111111111111111119;
                                Function0 function111111111111111111111111111111111111 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111111111111111;
                                str3 = str9;
                            } else {
                                String str1111111111111111111111111111111111110 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str1111111111111111111111111111111111110;
                                Function0 function111111111111111111111111111111111112 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function111111111111111111111111111111111112;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str1111111111111111111111111111111111111 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111111111111111111111111;
                        Function0 function111111111111111111111111111111111113 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111111111111111111111111113;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str1111111111111111111111111111111111112 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111111111112;
                            Function0 function111111111111111111111111111111111114 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111111111114;
                            str3 = str9;
                        } else {
                            String str1111111111111111111111111111111111113 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111111111113;
                            Function0 function111111111111111111111111111111111115 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111111111115;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) == 0) {
                    str8 = null;
                } else {
                    if (jVar != null) {
                        observableField3 = jVar.f40956k;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (jVar != null) {
                        observableArrayList2 = jVar.L;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(12, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j3 & j5) != 0) {
                    if (jVar != null) {
                        observableField2 = jVar.f40950e;
                    } else {
                        observableField2 = null;
                    }
                    str9 = str8;
                    R(13, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        String str1111111111111111111111111111111111114 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111111111111111111111114;
                        Function0 function111111111111111111111111111111111116 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111111111111111111111111116;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str1111111111111111111111111111111111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111111111115;
                            Function0 function111111111111111111111111111111111117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111111111117;
                            str3 = str9;
                        } else {
                            String str1111111111111111111111111111111111116 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str1111111111111111111111111111111111116;
                            Function0 function111111111111111111111111111111111118 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function111111111111111111111111111111111118;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    str9 = str8;
                }
                if ((j3 & j4) == 0) {
                    String str1111111111111111111111111111111111117 = str6;
                    str4 = str7;
                    i2 = i9;
                    aVar2 = aVar4;
                    str5 = str1111111111111111111111111111111111117;
                    Function0 function111111111111111111111111111111111119 = function1;
                    aVar = aVar3;
                    observableArrayList = observableArrayList2;
                    function0 = function111111111111111111111111111111111119;
                    str3 = str9;
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.f40951f;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        String str1111111111111111111111111111111111118 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111111111111111111111118;
                        Function0 function1111111111111111111111111111111111110 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111111111111111111111110;
                        str3 = str9;
                    } else {
                        String str1111111111111111111111111111111111119 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111111111111111111111119;
                        Function0 function1111111111111111111111111111111111111 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111111111111111111111111;
                        str3 = str9;
                        str = null;
                    }
                }
            } else {
                j7 = 100352;
            }
            if ((j2 & 98560) == 0) {
                function1 = null;
            } else {
                if (jVar != null) {
                    observableField4 = jVar.f40955j;
                } else {
                    observableField4 = null;
                }
                R(8, observableField4);
                if (observableField4 != null) {
                    function1 = (Function0) observableField4.e();
                } else {
                    function1 = null;
                }
            }
            if ((j2 & 98816) != 0) {
                if (jVar != null) {
                    observableInt2 = jVar.f40949d;
                } else {
                    observableInt2 = null;
                }
                j8 = 99328;
                R(9, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j2 & j8) != 0) {
                    if (jVar != null) {
                        observableInt = jVar.S;
                    } else {
                        observableInt = null;
                    }
                    j3 = j2;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j7) == 0) {
                        str8 = null;
                    } else {
                        if (jVar != null) {
                            observableField3 = jVar.f40956k;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (jVar != null) {
                            observableArrayList2 = jVar.L;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (jVar != null) {
                            observableField2 = jVar.f40950e;
                        } else {
                            observableField2 = null;
                        }
                        str9 = str8;
                        R(13, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            String str11111111111111111111111111111111111110 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111111111110;
                            Function0 function1111111111111111111111111111111111112 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111111111112;
                            str3 = str9;
                            str = null;
                        } else {
                            if (jVar != null) {
                                observableField = jVar.f40951f;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                String str11111111111111111111111111111111111111 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111111111111111;
                                Function0 function1111111111111111111111111111111111113 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111111111113;
                                str3 = str9;
                            } else {
                                String str11111111111111111111111111111111111112 = str6;
                                str4 = str7;
                                i2 = i9;
                                aVar2 = aVar4;
                                str5 = str11111111111111111111111111111111111112;
                                Function0 function1111111111111111111111111111111111114 = function1;
                                aVar = aVar3;
                                observableArrayList = observableArrayList2;
                                function0 = function1111111111111111111111111111111111114;
                                str3 = str9;
                                str = null;
                            }
                        }
                    } else {
                        str9 = str8;
                    }
                    if ((j3 & j4) == 0) {
                        String str11111111111111111111111111111111111113 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111111111111111111111113;
                        Function0 function1111111111111111111111111111111111115 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111111111111111111111115;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str11111111111111111111111111111111111114 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111111111114;
                            Function0 function1111111111111111111111111111111111116 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111111111116;
                            str3 = str9;
                        } else {
                            String str11111111111111111111111111111111111115 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111111111115;
                            Function0 function1111111111111111111111111111111111117 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111111111117;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) == 0) {
                    str8 = null;
                } else {
                    if (jVar != null) {
                        observableField3 = jVar.f40956k;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (jVar != null) {
                        observableArrayList2 = jVar.L;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(12, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j3 & j5) != 0) {
                    if (jVar != null) {
                        observableField2 = jVar.f40950e;
                    } else {
                        observableField2 = null;
                    }
                    str9 = str8;
                    R(13, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        String str11111111111111111111111111111111111116 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str11111111111111111111111111111111111116;
                        Function0 function1111111111111111111111111111111111118 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function1111111111111111111111111111111111118;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str11111111111111111111111111111111111117 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111111111117;
                            Function0 function1111111111111111111111111111111111119 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function1111111111111111111111111111111111119;
                            str3 = str9;
                        } else {
                            String str11111111111111111111111111111111111118 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str11111111111111111111111111111111111118;
                            Function0 function11111111111111111111111111111111111110 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111111111110;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    str9 = str8;
                }
                if ((j3 & j4) == 0) {
                    String str11111111111111111111111111111111111119 = str6;
                    str4 = str7;
                    i2 = i9;
                    aVar2 = aVar4;
                    str5 = str11111111111111111111111111111111111119;
                    Function0 function11111111111111111111111111111111111111 = function1;
                    aVar = aVar3;
                    observableArrayList = observableArrayList2;
                    function0 = function11111111111111111111111111111111111111;
                    str3 = str9;
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.f40951f;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        String str111111111111111111111111111111111111110 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111111111111110;
                        Function0 function11111111111111111111111111111111111112 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111111111111112;
                        str3 = str9;
                    } else {
                        String str111111111111111111111111111111111111111 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111111111111111;
                        Function0 function11111111111111111111111111111111111113 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111111111111113;
                        str3 = str9;
                        str = null;
                    }
                }
            } else {
                j8 = 99328;
            }
            if ((j2 & j8) != 0) {
                if (jVar != null) {
                    observableInt = jVar.S;
                } else {
                    observableInt = null;
                }
                j3 = j2;
                R(10, observableInt);
                if (observableInt != null) {
                }
                if ((j3 & j7) == 0) {
                    str8 = null;
                } else {
                    if (jVar != null) {
                        observableField3 = jVar.f40956k;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (jVar != null) {
                        observableArrayList2 = jVar.L;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(12, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j3 & j5) != 0) {
                    if (jVar != null) {
                        observableField2 = jVar.f40950e;
                    } else {
                        observableField2 = null;
                    }
                    str9 = str8;
                    R(13, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        String str111111111111111111111111111111111111112 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111111111111112;
                        Function0 function11111111111111111111111111111111111114 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111111111111114;
                        str3 = str9;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f40951f;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            String str111111111111111111111111111111111111113 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111111111113;
                            Function0 function11111111111111111111111111111111111115 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111111111115;
                            str3 = str9;
                        } else {
                            String str111111111111111111111111111111111111114 = str6;
                            str4 = str7;
                            i2 = i9;
                            aVar2 = aVar4;
                            str5 = str111111111111111111111111111111111111114;
                            Function0 function11111111111111111111111111111111111116 = function1;
                            aVar = aVar3;
                            observableArrayList = observableArrayList2;
                            function0 = function11111111111111111111111111111111111116;
                            str3 = str9;
                            str = null;
                        }
                    }
                } else {
                    str9 = str8;
                }
                if ((j3 & j4) == 0) {
                    String str111111111111111111111111111111111111115 = str6;
                    str4 = str7;
                    i2 = i9;
                    aVar2 = aVar4;
                    str5 = str111111111111111111111111111111111111115;
                    Function0 function11111111111111111111111111111111111117 = function1;
                    aVar = aVar3;
                    observableArrayList = observableArrayList2;
                    function0 = function11111111111111111111111111111111111117;
                    str3 = str9;
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.f40951f;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        String str111111111111111111111111111111111111116 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111111111111116;
                        Function0 function11111111111111111111111111111111111118 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111111111111118;
                        str3 = str9;
                    } else {
                        String str111111111111111111111111111111111111117 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111111111111117;
                        Function0 function11111111111111111111111111111111111119 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function11111111111111111111111111111111111119;
                        str3 = str9;
                        str = null;
                    }
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j7) == 0) {
                str8 = null;
            } else {
                if (jVar != null) {
                    observableField3 = jVar.f40956k;
                } else {
                    observableField3 = null;
                }
                R(11, observableField3);
                if (observableField3 != null) {
                    str8 = (String) observableField3.e();
                } else {
                    str8 = null;
                }
            }
            if ((j3 & j6) != 0) {
                if (jVar != null) {
                    observableArrayList2 = jVar.L;
                } else {
                    observableArrayList2 = null;
                }
                T(12, observableArrayList2);
            } else {
                observableArrayList2 = null;
            }
            if ((j3 & j5) != 0) {
                if (jVar != null) {
                    observableField2 = jVar.f40950e;
                } else {
                    observableField2 = null;
                }
                str9 = str8;
                R(13, observableField2);
                if (observableField2 != null) {
                }
                if ((j3 & j4) == 0) {
                    String str111111111111111111111111111111111111118 = str6;
                    str4 = str7;
                    i2 = i9;
                    aVar2 = aVar4;
                    str5 = str111111111111111111111111111111111111118;
                    Function0 function111111111111111111111111111111111111110 = function1;
                    aVar = aVar3;
                    observableArrayList = observableArrayList2;
                    function0 = function111111111111111111111111111111111111110;
                    str3 = str9;
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.f40951f;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        String str111111111111111111111111111111111111119 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str111111111111111111111111111111111111119;
                        Function0 function111111111111111111111111111111111111111 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111111111111111111111111111111;
                        str3 = str9;
                    } else {
                        String str1111111111111111111111111111111111111110 = str6;
                        str4 = str7;
                        i2 = i9;
                        aVar2 = aVar4;
                        str5 = str1111111111111111111111111111111111111110;
                        Function0 function111111111111111111111111111111111111112 = function1;
                        aVar = aVar3;
                        observableArrayList = observableArrayList2;
                        function0 = function111111111111111111111111111111111111112;
                        str3 = str9;
                        str = null;
                    }
                }
            } else {
                str9 = str8;
            }
            if ((j3 & j4) == 0) {
                String str1111111111111111111111111111111111111111 = str6;
                str4 = str7;
                i2 = i9;
                aVar2 = aVar4;
                str5 = str1111111111111111111111111111111111111111;
                Function0 function111111111111111111111111111111111111113 = function1;
                aVar = aVar3;
                observableArrayList = observableArrayList2;
                function0 = function111111111111111111111111111111111111113;
                str3 = str9;
                str = null;
            } else {
                if (jVar != null) {
                    observableField = jVar.f40951f;
                } else {
                    observableField = null;
                }
                R(14, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                    String str1111111111111111111111111111111111111112 = str6;
                    str4 = str7;
                    i2 = i9;
                    aVar2 = aVar4;
                    str5 = str1111111111111111111111111111111111111112;
                    Function0 function111111111111111111111111111111111111114 = function1;
                    aVar = aVar3;
                    observableArrayList = observableArrayList2;
                    function0 = function111111111111111111111111111111111111114;
                    str3 = str9;
                } else {
                    String str1111111111111111111111111111111111111113 = str6;
                    str4 = str7;
                    i2 = i9;
                    aVar2 = aVar4;
                    str5 = str1111111111111111111111111111111111111113;
                    Function0 function111111111111111111111111111111111111115 = function1;
                    aVar = aVar3;
                    observableArrayList = observableArrayList2;
                    function0 = function111111111111111111111111111111111111115;
                    str3 = str9;
                    str = null;
                }
            }
        } else {
            j3 = j2;
            j4 = 114688;
            j5 = 106496;
            j6 = 102400;
            j7 = 100352;
            j8 = 99328;
            str = null;
            str2 = null;
            str3 = null;
            i2 = 0;
            i3 = 0;
            str4 = null;
            i4 = 0;
            i5 = 0;
            observableArrayList = null;
            str5 = null;
            i6 = 0;
            i7 = 0;
            aVar = null;
            aVar2 = null;
            function0 = null;
            i8 = 0;
        }
        long j9 = j3 & 65536;
        HashMap map = j9 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.b.getF87262a() : null;
        if ((j3 & 98304) != 0) {
            this.w.Z(aVar);
            RecyclerView recyclerView = this.A;
            recyclerView.getClass();
            aVar2.getClass();
            recyclerView.setItemAnimator(aVar2);
        }
        if ((j3 & 98816) != 0) {
            kotlin.jvm.internal.m.d(this.A, i2);
        }
        if (j9 != 0) {
            androidx.camera.core.impl.utils.executor.i.W(this.A, map);
            this.D.e0(Boolean.TRUE);
        }
        if ((j3 & j6) != 0) {
            androidx.camera.core.impl.utils.executor.i.b0(this.A, observableArrayList);
        }
        if ((j3 & 98320) != 0) {
            RecyclerView recyclerView2 = this.A;
            recyclerView2.getClass();
            recyclerView2.u0(i4);
        }
        if ((j3 & 98368) != 0) {
            RecyclerView recyclerView3 = this.A;
            recyclerView3.getClass();
            if (i6 >= 0) {
                recyclerView3.y0(i6);
            }
        }
        if ((j3 & 98336) != 0) {
            RecyclerView recyclerView4 = this.A;
            recyclerView4.getClass();
            Context context = recyclerView4.getContext();
            SwiggySmoothLinearLayoutManager swiggySmoothLinearLayoutManager = new SwiggySmoothLinearLayoutManager(context);
            swiggySmoothLinearLayoutManager.H = true;
            swiggySmoothLinearLayoutManager.J = i5;
            swiggySmoothLinearLayoutManager.I = 80;
            swiggySmoothLinearLayoutManager.A1(context);
            recyclerView4.setLayoutManager(swiggySmoothLinearLayoutManager);
        }
        if ((j3 & 98432) != 0) {
            kotlin.jvm.internal.m.d(this.B, i7);
        }
        if ((j3 & 98312) != 0) {
            kotlin.jvm.internal.m.d(this.C, i3);
        }
        if ((j3 & j7) != 0) {
            this.D.Z(str3);
        }
        if ((j3 & 98560) != 0) {
            this.D.a0(function0);
        }
        if ((j3 & j4) != 0) {
            this.D.c0(str);
        }
        if ((j3 & j5) != 0) {
            this.D.d0(str2);
        }
        if ((j3 & 98305) != 0) {
            this.x.setSubtitle(str5);
        }
        if ((j3 & 98308) != 0) {
            this.x.setTitle(str4);
        }
        if ((j3 & j8) != 0) {
            kotlin.jvm.internal.m.d(this.y, i8);
        }
        this.w.h();
        this.D.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.w.p() || this.D.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 65536L;
        }
        this.w.t();
        this.D.t();
        C();
    }
}
