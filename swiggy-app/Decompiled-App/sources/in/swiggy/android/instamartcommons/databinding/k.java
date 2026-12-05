package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonapp.databinding.h7;
import in.swiggy.android.discovery.splitpage.s;
import in.swiggy.android.filters_kit.FilterUiType;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends z {
    public static final androidx.work.impl.model.z E;
    public static final SparseIntArray F;
    public final androidx.compose.runtime.internal.b A;
    public in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h B;
    public final ConstraintLayout C;
    public long D;
    public final FrameLayout w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public final h7 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        E = zVar;
        zVar.Q(0, new String[]{"split_card_shimmer_layout_no_filters"}, new int[]{5}, new int[]{in.swiggy.android.commonapp.i.split_card_shimmer_layout_no_filters});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.non_scrollable_sticky_header_layout, 2);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.split_card_listing_container, 3);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.include_instamart_error_layout, 4);
    }

    public k(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, E, F);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        h7 h7Var = (h7) objArrX[5];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        super(6, view, gVar);
        this.w = frameLayout;
        this.x = bVar;
        this.y = bVar2;
        this.z = h7Var;
        this.A = bVar3;
        this.D = -1L;
        frameLayout.setTag(null);
        bVar.f6555e = this;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        bVar2.f6555e = this;
        if (h7Var != null) {
            h7Var.f10148k = this;
        }
        bVar3.f6555e = this;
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 16;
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
            this.D |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h) obj;
        synchronized (this) {
            this.D |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e0  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.discovery.splitpage.i iVar;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        FilterUiType filterUiType;
        s sVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        FilterUiType filterUiType2;
        s sVar2;
        ObservableField observableField;
        in.swiggy.android.discovery.splitpage.i iVar2;
        boolean z6;
        ObservableBoolean observableBoolean;
        ObservableField observableField2;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.viewmodelfactoryutils.error.j jVar;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar = this.B;
        if ((254 & j2) != 0) {
            if ((j2 & 192) != 0) {
                if (hVar != null) {
                    jVar = (in.swiggy.android.viewmodelfactoryutils.error.j) hVar.O.getF87262a();
                    filterUiType2 = hVar.f55106g;
                } else {
                    filterUiType2 = null;
                    jVar = null;
                }
                dVarC = jVar != null ? jVar.c() : null;
            } else {
                filterUiType2 = null;
                dVarC = null;
            }
            if ((j2 & 194) != 0) {
                j4 = 224;
                ObservableBoolean observableBoolean3 = hVar != null ? hVar.S : null;
                R(1, observableBoolean3);
                z2 = observableBoolean3 != null ? observableBoolean3.b : false;
                if ((j2 & 196) != 0) {
                    if (hVar != null) {
                        observableBoolean2 = hVar.o;
                    } else {
                        observableBoolean2 = null;
                    }
                    j5 = 208;
                    R(2, observableBoolean2);
                    z3 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j2 & 200) != 0) {
                        if (hVar != null) {
                            observableField2 = hVar.V;
                        } else {
                            observableField2 = null;
                        }
                        R(3, observableField2);
                        if (observableField2 != null) {
                            sVar2 = (s) observableField2.e();
                        } else {
                            sVar2 = null;
                        }
                        z4 = sVar2 != null;
                        if ((j2 & j5) != 0) {
                            j3 = 200;
                            if (hVar != null) {
                                observableBoolean = hVar.T;
                            } else {
                                observableBoolean = null;
                            }
                            R(4, observableBoolean);
                            z5 = observableBoolean != null ? observableBoolean.b : false;
                            if ((j2 & j4) != 0) {
                                if (hVar != null) {
                                    observableField = hVar.W;
                                } else {
                                    observableField = null;
                                }
                                R(5, observableField);
                                iVar2 = observableField != null ? (in.swiggy.android.discovery.splitpage.i) observableField.e() : null;
                                if (iVar2 != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                sVar = sVar2;
                                iVar = iVar2;
                                filterUiType = filterUiType2;
                                z = z6;
                            } else {
                                sVar = sVar2;
                                iVar = null;
                                filterUiType = filterUiType2;
                                z = false;
                            }
                        } else {
                            j3 = 200;
                        }
                        if ((j2 & j4) != 0) {
                            if (hVar != null) {
                                observableField = hVar.W;
                            } else {
                                observableField = null;
                            }
                            R(5, observableField);
                            if (observableField != null) {
                            }
                            if (iVar2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            sVar = sVar2;
                            iVar = iVar2;
                            filterUiType = filterUiType2;
                            z = z6;
                        } else {
                            sVar = sVar2;
                            iVar = null;
                            filterUiType = filterUiType2;
                            z = false;
                        }
                    } else {
                        sVar2 = null;
                    }
                    if ((j2 & j5) != 0) {
                        j3 = 200;
                        if (hVar != null) {
                            observableBoolean = hVar.T;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (hVar != null) {
                                observableField = hVar.W;
                            } else {
                                observableField = null;
                            }
                            R(5, observableField);
                            if (observableField != null) {
                            }
                            if (iVar2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            sVar = sVar2;
                            iVar = iVar2;
                            filterUiType = filterUiType2;
                            z = z6;
                        } else {
                            sVar = sVar2;
                            iVar = null;
                            filterUiType = filterUiType2;
                            z = false;
                        }
                    } else {
                        j3 = 200;
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            observableField = hVar.W;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                        }
                        if (iVar2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        sVar = sVar2;
                        iVar = iVar2;
                        filterUiType = filterUiType2;
                        z = z6;
                    } else {
                        sVar = sVar2;
                        iVar = null;
                        filterUiType = filterUiType2;
                        z = false;
                    }
                } else {
                    j5 = 208;
                }
                if ((j2 & 200) != 0) {
                    if (hVar != null) {
                        observableField2 = hVar.V;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        sVar2 = (s) observableField2.e();
                    } else {
                        sVar2 = null;
                    }
                    if (sVar2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        j3 = 200;
                        if (hVar != null) {
                            observableBoolean = hVar.T;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (hVar != null) {
                                observableField = hVar.W;
                            } else {
                                observableField = null;
                            }
                            R(5, observableField);
                            if (observableField != null) {
                            }
                            if (iVar2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            sVar = sVar2;
                            iVar = iVar2;
                            filterUiType = filterUiType2;
                            z = z6;
                        } else {
                            sVar = sVar2;
                            iVar = null;
                            filterUiType = filterUiType2;
                            z = false;
                        }
                    } else {
                        j3 = 200;
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            observableField = hVar.W;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                        }
                        if (iVar2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        sVar = sVar2;
                        iVar = iVar2;
                        filterUiType = filterUiType2;
                        z = z6;
                    } else {
                        sVar = sVar2;
                        iVar = null;
                        filterUiType = filterUiType2;
                        z = false;
                    }
                } else {
                    sVar2 = null;
                }
                if ((j2 & j5) != 0) {
                    j3 = 200;
                    if (hVar != null) {
                        observableBoolean = hVar.T;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            observableField = hVar.W;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                        }
                        if (iVar2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        sVar = sVar2;
                        iVar = iVar2;
                        filterUiType = filterUiType2;
                        z = z6;
                    } else {
                        sVar = sVar2;
                        iVar = null;
                        filterUiType = filterUiType2;
                        z = false;
                    }
                } else {
                    j3 = 200;
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        observableField = hVar.W;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                    }
                    if (iVar2 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    sVar = sVar2;
                    iVar = iVar2;
                    filterUiType = filterUiType2;
                    z = z6;
                } else {
                    sVar = sVar2;
                    iVar = null;
                    filterUiType = filterUiType2;
                    z = false;
                }
            } else {
                j4 = 224;
            }
            if ((j2 & 196) != 0) {
                if (hVar != null) {
                    observableBoolean2 = hVar.o;
                } else {
                    observableBoolean2 = null;
                }
                j5 = 208;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & 200) != 0) {
                    if (hVar != null) {
                        observableField2 = hVar.V;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        sVar2 = (s) observableField2.e();
                    } else {
                        sVar2 = null;
                    }
                    if (sVar2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        j3 = 200;
                        if (hVar != null) {
                            observableBoolean = hVar.T;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (hVar != null) {
                                observableField = hVar.W;
                            } else {
                                observableField = null;
                            }
                            R(5, observableField);
                            if (observableField != null) {
                            }
                            if (iVar2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            sVar = sVar2;
                            iVar = iVar2;
                            filterUiType = filterUiType2;
                            z = z6;
                        } else {
                            sVar = sVar2;
                            iVar = null;
                            filterUiType = filterUiType2;
                            z = false;
                        }
                    } else {
                        j3 = 200;
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            observableField = hVar.W;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                        }
                        if (iVar2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        sVar = sVar2;
                        iVar = iVar2;
                        filterUiType = filterUiType2;
                        z = z6;
                    } else {
                        sVar = sVar2;
                        iVar = null;
                        filterUiType = filterUiType2;
                        z = false;
                    }
                } else {
                    sVar2 = null;
                }
                if ((j2 & j5) != 0) {
                    j3 = 200;
                    if (hVar != null) {
                        observableBoolean = hVar.T;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            observableField = hVar.W;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                        }
                        if (iVar2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        sVar = sVar2;
                        iVar = iVar2;
                        filterUiType = filterUiType2;
                        z = z6;
                    } else {
                        sVar = sVar2;
                        iVar = null;
                        filterUiType = filterUiType2;
                        z = false;
                    }
                } else {
                    j3 = 200;
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        observableField = hVar.W;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                    }
                    if (iVar2 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    sVar = sVar2;
                    iVar = iVar2;
                    filterUiType = filterUiType2;
                    z = z6;
                } else {
                    sVar = sVar2;
                    iVar = null;
                    filterUiType = filterUiType2;
                    z = false;
                }
            } else {
                j5 = 208;
            }
            if ((j2 & 200) != 0) {
                if (hVar != null) {
                    observableField2 = hVar.V;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    sVar2 = (s) observableField2.e();
                } else {
                    sVar2 = null;
                }
                if (sVar2 != null) {
                }
                if ((j2 & j5) != 0) {
                    j3 = 200;
                    if (hVar != null) {
                        observableBoolean = hVar.T;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            observableField = hVar.W;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                        }
                        if (iVar2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        sVar = sVar2;
                        iVar = iVar2;
                        filterUiType = filterUiType2;
                        z = z6;
                    } else {
                        sVar = sVar2;
                        iVar = null;
                        filterUiType = filterUiType2;
                        z = false;
                    }
                } else {
                    j3 = 200;
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        observableField = hVar.W;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                    }
                    if (iVar2 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    sVar = sVar2;
                    iVar = iVar2;
                    filterUiType = filterUiType2;
                    z = z6;
                } else {
                    sVar = sVar2;
                    iVar = null;
                    filterUiType = filterUiType2;
                    z = false;
                }
            } else {
                sVar2 = null;
            }
            if ((j2 & j5) != 0) {
                j3 = 200;
                if (hVar != null) {
                    observableBoolean = hVar.T;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        observableField = hVar.W;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                    }
                    if (iVar2 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    sVar = sVar2;
                    iVar = iVar2;
                    filterUiType = filterUiType2;
                    z = z6;
                } else {
                    sVar = sVar2;
                    iVar = null;
                    filterUiType = filterUiType2;
                    z = false;
                }
            } else {
                j3 = 200;
            }
            if ((j2 & j4) != 0) {
                if (hVar != null) {
                    observableField = hVar.W;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                }
                if (iVar2 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                sVar = sVar2;
                iVar = iVar2;
                filterUiType = filterUiType2;
                z = z6;
            } else {
                sVar = sVar2;
                iVar = null;
                filterUiType = filterUiType2;
                z = false;
            }
        } else {
            j3 = 200;
            j4 = 224;
            j5 = 208;
            iVar = null;
            dVarC = null;
            filterUiType = null;
            sVar = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            if (!this.y.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z);
            }
            if (this.y.m()) {
                ((z) this.y.b).N(225, iVar);
            }
        }
        if ((j2 & 194) != 0) {
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z2);
            }
            if (this.x.m()) {
                ((z) this.x.b).N(96, Boolean.valueOf(z2));
            }
        }
        if ((j2 & 192) != 0) {
            if (this.x.m()) {
                ((z) this.x.b).N(225, dVarC);
            }
            this.z.Z(filterUiType);
        }
        if ((128 & j2) != 0) {
            ConstraintLayout constraintLayout = this.C;
            constraintLayout.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(constraintLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp), 9));
            constraintLayout.setClipToOutline(true);
            ConstraintLayout constraintLayout2 = this.C;
            in.swiggy.android.instamart_widgets.di.a.M(constraintLayout2, constraintLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp), this.C.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp), this.C.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp), this.C.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp), z.n(this.C, in.swiggy.android.instamartcommons.b.white));
            this.z.c0(Boolean.TRUE);
        }
        if ((j2 & 196) != 0) {
            this.z.a0(Boolean.valueOf(z3));
        }
        if ((j2 & j5) != 0) {
            this.z.d0(Boolean.valueOf(z5));
        }
        if ((j2 & j3) != 0) {
            if (!this.A.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z4);
            }
            if (this.A.m()) {
                ((z) this.A.b).N(225, sVar);
            }
        }
        this.z.h();
        z zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        z zVar3 = (z) this.A.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 128L;
        }
        this.z.t();
        C();
    }
}
