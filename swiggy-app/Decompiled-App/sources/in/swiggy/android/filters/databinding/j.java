package in.swiggy.android.filters.databinding;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import androidx.work.impl.model.p;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.smoothlayoutmanager.SwiggySmoothLinearLayoutManager;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.m;
import in.swiggy.android.n;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.view.filtergroup.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends z {
    public final SwiggyCommonRecyclerView w;
    public final View x;
    public in.swiggy.android.filtergroup.b y;
    public long z;

    /* JADX WARN: Illegal instructions before constructor call */
    public j(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = z.y(gVar, viewArr, 2, null, null);
        View view = viewArr[0];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrY[0];
        View view2 = (View) objArrY[1];
        super(11, view, gVar);
        this.w = swiggyCommonRecyclerView;
        this.x = view2;
        this.z = -1L;
        swiggyCommonRecyclerView.setTag(null);
        view2.setTag(null);
        L(viewArr);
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
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.z |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (184 != i2) {
            return false;
        }
        Z((in.swiggy.android.filtergroup.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.filtergroup.b bVar) {
        this.y = bVar;
        synchronized (this) {
            this.z |= 2048;
        }
        c(184);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0202  */
    /* JADX WARN: Code duplicated, block: B:136:0x0232  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:69:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0116  */
    /* JADX WARN: Code duplicated, block: B:76:0x0119  */
    /* JADX WARN: Code duplicated, block: B:80:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0124  */
    /* JADX WARN: Code duplicated, block: B:82:0x0127  */
    /* JADX WARN: Code duplicated, block: B:85:0x012f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0136  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        FilterUiType filterUiType;
        in.swiggy.android.commonsui.bindingadapters.h hVar;
        in.swiggy.android.listingkit.rv.b bVar;
        GradientDrawable gradientDrawable;
        q qVar;
        String str;
        String str2;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        boolean z4;
        int i6;
        in.swiggy.android.commonsui.rv.c cVarD;
        FilterUiType filterUiType2;
        FilterUiType filterUiType3;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableInt observableInt2;
        ObservableField observableField3;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.filtergroup.b bVar2 = this.y;
        if ((8191 & j2) != 0) {
            if ((j2 & 7169) != 0) {
                if (bVar2 != null) {
                    observableInt3 = bVar2.f50696j;
                    j4 = 6176;
                    observableInt4 = bVar2.f50697k;
                } else {
                    j4 = 6176;
                    observableInt3 = null;
                    observableInt4 = null;
                }
                R(0, observableInt3);
                R(10, observableInt4);
                i4 = observableInt3 != null ? observableInt3.b : 0;
                i5 = observableInt4 != null ? observableInt4.b : 0;
            } else {
                j4 = 6176;
                i4 = 0;
                i5 = 0;
            }
            if ((j2 & 6144) == 0 || bVar2 == null) {
                j5 = 6152;
                z3 = false;
                bVar = null;
                gradientDrawable = null;
            } else {
                z3 = bVar2.b;
                j5 = 6152;
                bVar = bVar2.p;
                gradientDrawable = bVar2.f50689c;
            }
            if ((j2 & 6722) != 0) {
                j6 = 6148;
                if (bVar2 != null) {
                    observableInt2 = bVar2.f50698l;
                    observableField3 = bVar2.f50699m;
                    observableBoolean3 = bVar2.n;
                } else {
                    observableBoolean3 = null;
                    observableInt2 = null;
                    observableField3 = null;
                }
                R(1, observableInt2);
                R(6, observableField3);
                R(9, observableBoolean3);
                i3 = observableInt2 != null ? observableInt2.b : 0;
                str = observableField3 != null ? (String) observableField3.e() : null;
                z2 = observableBoolean3 != null ? observableBoolean3.b : false;
                if ((j2 & 6544) != 0) {
                    if (bVar2 != null) {
                        str2 = bVar2.f50691e;
                        observableField2 = bVar2.f50692f;
                        qVar = bVar2.f50690d;
                        observableBoolean2 = bVar2.f50693g;
                    } else {
                        observableField2 = null;
                        qVar = null;
                        str2 = null;
                        observableBoolean2 = null;
                    }
                    j3 = j2;
                    R(4, observableField2);
                    T(7, qVar);
                    R(8, observableBoolean2);
                    if (observableField2 != null) {
                        filterUiType2 = (FilterUiType) observableField2.e();
                    } else {
                        filterUiType2 = null;
                    }
                    z4 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j3 & j6) == 0) {
                        hVar = null;
                    } else {
                        if (bVar2 != null) {
                            observableField = bVar2.f50694h;
                        } else {
                            observableField = null;
                        }
                        R(2, observableField);
                        if (observableField != null) {
                            hVar = (in.swiggy.android.commonsui.bindingadapters.h) observableField.e();
                        } else {
                            hVar = null;
                        }
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableBoolean = bVar2.f50695i;
                        } else {
                            observableBoolean = null;
                        }
                        filterUiType3 = filterUiType2;
                        R(3, observableBoolean);
                        boolean z5 = observableBoolean != null ? observableBoolean.b : false;
                        if ((j3 & j4) == 0) {
                            i2 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.o;
                            } else {
                                observableInt = null;
                            }
                            R(5, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                            } else {
                                i2 = 0;
                            }
                        }
                        z = z5;
                        filterUiType = filterUiType3;
                    } else {
                        filterUiType3 = filterUiType2;
                    }
                    if ((j3 & j4) == 0) {
                        i2 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.o;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    z = z5;
                    filterUiType = filterUiType3;
                } else {
                    j3 = j2;
                    filterUiType2 = null;
                    qVar = null;
                    str2 = null;
                }
                if ((j3 & j6) == 0) {
                    hVar = null;
                } else {
                    if (bVar2 != null) {
                        observableField = bVar2.f50694h;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        hVar = (in.swiggy.android.commonsui.bindingadapters.h) observableField.e();
                    } else {
                        hVar = null;
                    }
                }
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableBoolean = bVar2.f50695i;
                    } else {
                        observableBoolean = null;
                    }
                    filterUiType3 = filterUiType2;
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & j4) == 0) {
                        i2 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.o;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    z = z5;
                    filterUiType = filterUiType3;
                } else {
                    filterUiType3 = filterUiType2;
                }
                if ((j3 & j4) == 0) {
                    i2 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.o;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                z = z5;
                filterUiType = filterUiType3;
            } else {
                j6 = 6148;
                str = null;
                i3 = 0;
            }
            if ((j2 & 6544) != 0) {
                if (bVar2 != null) {
                    str2 = bVar2.f50691e;
                    observableField2 = bVar2.f50692f;
                    qVar = bVar2.f50690d;
                    observableBoolean2 = bVar2.f50693g;
                } else {
                    observableField2 = null;
                    qVar = null;
                    str2 = null;
                    observableBoolean2 = null;
                }
                j3 = j2;
                R(4, observableField2);
                T(7, qVar);
                R(8, observableBoolean2);
                if (observableField2 != null) {
                    filterUiType2 = (FilterUiType) observableField2.e();
                } else {
                    filterUiType2 = null;
                }
                if (observableBoolean2 != null) {
                }
                if ((j3 & j6) == 0) {
                    hVar = null;
                } else {
                    if (bVar2 != null) {
                        observableField = bVar2.f50694h;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        hVar = (in.swiggy.android.commonsui.bindingadapters.h) observableField.e();
                    } else {
                        hVar = null;
                    }
                }
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableBoolean = bVar2.f50695i;
                    } else {
                        observableBoolean = null;
                    }
                    filterUiType3 = filterUiType2;
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & j4) == 0) {
                        i2 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.o;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    z = z5;
                    filterUiType = filterUiType3;
                } else {
                    filterUiType3 = filterUiType2;
                }
                if ((j3 & j4) == 0) {
                    i2 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.o;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                z = z5;
                filterUiType = filterUiType3;
            } else {
                j3 = j2;
                filterUiType2 = null;
                qVar = null;
                str2 = null;
            }
            if ((j3 & j6) == 0) {
                hVar = null;
            } else {
                if (bVar2 != null) {
                    observableField = bVar2.f50694h;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    hVar = (in.swiggy.android.commonsui.bindingadapters.h) observableField.e();
                } else {
                    hVar = null;
                }
            }
            if ((j3 & j5) != 0) {
                if (bVar2 != null) {
                    observableBoolean = bVar2.f50695i;
                } else {
                    observableBoolean = null;
                }
                filterUiType3 = filterUiType2;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j3 & j4) == 0) {
                    i2 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.o;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                z = z5;
                filterUiType = filterUiType3;
            } else {
                filterUiType3 = filterUiType2;
            }
            if ((j3 & j4) == 0) {
                i2 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt = bVar2.o;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            z = z5;
            filterUiType = filterUiType3;
        } else {
            j3 = j2;
            j4 = 6176;
            j5 = 6152;
            j6 = 6148;
            filterUiType = null;
            hVar = null;
            bVar = null;
            gradientDrawable = null;
            qVar = null;
            str = null;
            str2 = null;
            i2 = 0;
            z = false;
            i3 = 0;
            z2 = false;
            i4 = 0;
            i5 = 0;
            z3 = false;
            z4 = false;
        }
        if ((j3 & j4) != 0) {
            v.E(this.w, i2);
        }
        if ((j3 & 4096) != 0) {
            in.swiggy.android.g.a(this.w);
        }
        if ((j3 & j6) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.w, hVar);
        }
        if ((j3 & j5) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.w, z);
        }
        if ((j3 & 6544) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.w;
            int i7 = n.f60174a;
            swiggyCommonRecyclerView.getClass();
            qVar.getClass();
            filterUiType.getClass();
            if (filterUiType != FilterUiType.DontKnowYet) {
                boolean z6 = swiggyCommonRecyclerView.getAdapter() == null;
                if (swiggyCommonRecyclerView.getAdapter() == null && (i6 = m.f55625a[filterUiType.ordinal()]) != 1) {
                    if (i6 == 2) {
                        kotlin.jvm.internal.m.V(swiggyCommonRecyclerView, (HashMap) in.swiggy.android.filtergroup.c.f50700a.getF87262a());
                    } else if (i6 == 3) {
                        kotlin.jvm.internal.m.V(swiggyCommonRecyclerView, (HashMap) in.swiggy.android.filtergroup.c.f50702d.getF87262a());
                    } else {
                        if (i6 != 4) {
                            p.j();
                            return;
                        }
                        HashMap map = (HashMap) in.swiggy.android.filtergroup.c.f50702d.getF87262a();
                        map.getClass();
                        if (!(swiggyCommonRecyclerView.getAdapter() instanceof in.swiggy.android.adapter.b)) {
                            swiggyCommonRecyclerView.setLayoutManager(new SwiggySmoothLinearLayoutManager(swiggyCommonRecyclerView.getContext(), 0));
                            Context context = swiggyCommonRecyclerView.getContext();
                            context.getClass();
                            ComponentCallbacks2 componentCallbacks2Q = com.facebook.appevents.internal.e.q(context);
                            boolean z7 = componentCallbacks2Q instanceof in.swiggy.android.commonsui.interfaces.a;
                            if (z7) {
                                in.swiggy.android.commonsui.interfaces.a aVar = z7 ? (in.swiggy.android.commonsui.interfaces.a) componentCallbacks2Q : null;
                                if (aVar != null) {
                                    cVarD = aVar.D();
                                } else {
                                    cVarD = null;
                                }
                            } else {
                                cVarD = null;
                            }
                            in.swiggy.android.adapter.b bVar3 = new in.swiggy.android.adapter.b(map, cVarD);
                            swiggyCommonRecyclerView.setAdapter(bVar3);
                            bVar3.f29930f = new WeakReference(swiggyCommonRecyclerView);
                        }
                    }
                }
                v0 adapter = swiggyCommonRecyclerView.getAdapter();
                in.swiggy.android.mvvm.recyclerview.adapter.c cVar = adapter instanceof in.swiggy.android.mvvm.recyclerview.adapter.c ? (in.swiggy.android.mvvm.recyclerview.adapter.c) adapter : null;
                if (cVar != null) {
                    cVar.z(qVar);
                }
                v0 adapter2 = swiggyCommonRecyclerView.getAdapter();
                in.swiggy.android.adapter.b bVar4 = adapter2 instanceof in.swiggy.android.adapter.b ? (in.swiggy.android.adapter.b) adapter2 : null;
                boolean zIsShown = swiggyCommonRecyclerView.isShown();
                if (bVar4 != null) {
                    if (z6) {
                        bVar4.f29932h = false;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : qVar) {
                            if (obj instanceof r) {
                                arrayList.add(obj);
                            }
                        }
                        bVar4.f29931g = arrayList;
                    } else if (z4 || !zIsShown) {
                        bVar4.f29932h = false;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : qVar) {
                            if (obj2 instanceof r) {
                                arrayList2.add(obj2);
                            }
                        }
                        bVar4.f29931g = arrayList2;
                        if (z4) {
                            swiggyCommonRecyclerView.u0(0);
                        }
                        bVar4.h();
                    } else {
                        bVar4.f29932h = true;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : qVar) {
                            if (obj3 instanceof r) {
                                arrayList3.add(obj3);
                            }
                        }
                        bVar4.x(str2, arrayList3, true);
                    }
                }
                swiggyCommonRecyclerView.setTag(-201, qVar);
            }
        }
        if ((j3 & 6722) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = this.w;
            Integer numValueOf = Integer.valueOf(i3);
            WeakHashMap weakHashMap = in.swiggy.android.g.f51602a;
            swiggyCommonRecyclerView2.getClass();
            WeakHashMap weakHashMap2 = in.swiggy.android.g.f51602a;
            if (!weakHashMap2.containsKey(swiggyCommonRecyclerView2)) {
                in.swiggy.android.f fVar = new in.swiggy.android.f(swiggyCommonRecyclerView2, 0);
                weakHashMap2.put(swiggyCommonRecyclerView2, fVar);
                swiggyCommonRecyclerView2.addOnAttachStateChangeListener(fVar);
            }
            if (str != null && z2) {
                in.swiggy.android.commons.utils.p.h(250L, new androidx.compose.foundation.gestures.h(17, swiggyCommonRecyclerView2, numValueOf, str));
            }
        }
        if ((j3 & 6144) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = this.w;
            int i8 = n.f60174a;
            swiggyCommonRecyclerView3.getClass();
            if (bVar != null) {
                swiggyCommonRecyclerView3.post(new com.moengage.campaigns.core.internal.ulink.d(24, bVar, swiggyCommonRecyclerView3));
            }
            this.x.setBackground(gradientDrawable);
            com.facebook.appevents.c.z0(this.x, z3);
        }
        if ((j3 & 7169) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView4 = this.w;
            int i9 = n.f60174a;
            swiggyCommonRecyclerView4.getClass();
            d1 layoutManager = swiggyCommonRecyclerView4.getLayoutManager();
            if (layoutManager == null || !(layoutManager instanceof LinearLayoutManager)) {
                return;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iQ = linearLayoutManager.Q();
            if (i4 < 0 || i4 >= iQ) {
                return;
            }
            linearLayoutManager.t1(i4, i5);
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
            this.z = 4096L;
        }
        C();
    }
}
