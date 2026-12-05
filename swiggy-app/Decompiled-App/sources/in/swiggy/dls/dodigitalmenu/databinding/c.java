package in.swiggy.dls.dodigitalmenu.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.view.filtergroup.FilterGroup;
import in.swiggy.android.view.filtergroup.u;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public final FilterGroup w;
    public in.swiggy.android.feature.search.facets.f x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        FilterGroup filterGroup = (FilterGroup) objArrX[1];
        this.w = filterGroup;
        this.y = -1L;
        linearLayoutCompat.setTag(null);
        filterGroup.setTag(null);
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
                    this.y |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 256;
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
        Z((in.swiggy.android.feature.search.facets.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.search.facets.f fVar) {
        this.x = fVar;
        synchronized (this) {
            this.y |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0140  */
    /* JADX WARN: Code duplicated, block: B:102:0x0159  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0102  */
    /* JADX WARN: Code duplicated, block: B:80:0x0107  */
    /* JADX WARN: Code duplicated, block: B:83:0x0110  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x011a  */
    /* JADX WARN: Code duplicated, block: B:89:0x011d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0122  */
    /* JADX WARN: Code duplicated, block: B:91:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    /* JADX WARN: Code duplicated, block: B:96:0x0134  */
    /* JADX WARN: Code duplicated, block: B:97:0x0137  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        String str2;
        in.swiggy.android.listingkit.f fVar;
        in.swiggy.android.feature.search.facets.e eVar;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        FilterUiType filterUiType;
        boolean z4;
        boolean z5;
        int i7;
        FilterUiType filterUiTypeT0;
        String str3;
        ObservableArrayList observableArrayList;
        long j7;
        int i8;
        long j8;
        int i9;
        long j9;
        long j10;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        boolean z6;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableIntA1;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.search.facets.f fVar2 = this.x;
        ObservableArrayList observableArrayList2 = null;
        str = null;
        String str4 = null;
        if ((2047 & j2) != 0) {
            if ((j2 & 1537) == 0) {
                z5 = false;
            } else {
                ObservableBoolean observableBoolean2 = fVar2 != null ? fVar2.L : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                } else {
                    z5 = false;
                }
            }
            if ((j2 & 1542) != 0) {
                if (fVar2 != null) {
                    observableInt4 = fVar2.U1;
                    observableInt3 = fVar2.V1;
                } else {
                    observableInt3 = null;
                    observableInt4 = null;
                }
                R(1, observableInt4);
                R(2, observableInt3);
                i7 = observableInt4 != null ? observableInt4.b : 0;
                int i10 = observableInt3 != null ? observableInt3.b : 0;
                if ((j2 & 1600) != 0) {
                    if (fVar2 != null) {
                        filterUiTypeT0 = fVar2.T0();
                        j4 = 4096;
                        z2 = fVar2.F;
                        str3 = fVar2.D;
                        j5 = 1728;
                        observableArrayList = fVar2.U;
                    } else {
                        j4 = 4096;
                        j5 = 1728;
                        filterUiTypeT0 = null;
                        str3 = null;
                        observableArrayList = null;
                        z2 = false;
                    }
                    T(6, observableArrayList);
                } else {
                    j4 = 4096;
                    j5 = 1728;
                    filterUiTypeT0 = null;
                    str3 = null;
                    observableArrayList = null;
                    z2 = false;
                }
                if ((j2 & 1544) != 0) {
                    if (fVar2 != null) {
                        observableIntA1 = fVar2.a1();
                    } else {
                        observableIntA1 = null;
                    }
                    j6 = 1568;
                    R(3, observableIntA1);
                    i6 = observableIntA1 != null ? observableIntA1.b : 0;
                    if ((j2 & 1536) != 0 || fVar2 == null) {
                        fVar = null;
                        eVar = null;
                    } else {
                        fVar = fVar2.p1;
                        eVar = fVar2.j2;
                    }
                    if ((j2 & 1552) != 0) {
                        j3 = 1552;
                        if (fVar2 != null) {
                            observableInt2 = fVar2.E;
                        } else {
                            observableInt2 = null;
                        }
                        R(4, observableInt2);
                        int i11 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j2 & j6) != 0) {
                            if (fVar2 != null) {
                                observableInt = fVar2.G;
                            } else {
                                observableInt = null;
                            }
                            j7 = j2;
                            R(5, observableInt);
                            i8 = observableInt != null ? observableInt.b : 0;
                            j8 = j7 & j5;
                            if (j8 != 0) {
                                if (fVar2 != null) {
                                    observableBoolean = fVar2.C1;
                                } else {
                                    observableBoolean = null;
                                }
                                i9 = i8;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                z3 = !z6;
                                if (j8 != 0) {
                                    j9 = j7;
                                } else if (z6) {
                                    j9 = j7 | 2048;
                                } else {
                                    j9 = j7 | j4;
                                }
                            } else {
                                i9 = i8;
                                j9 = j7;
                                z3 = false;
                            }
                            if ((j9 & 1792) != 0) {
                                j10 = j9;
                                if (fVar2 != null) {
                                    observableField = fVar2.J;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str4 = (String) observableField.e();
                                }
                            } else {
                                j10 = j9;
                            }
                            ObservableArrayList observableArrayList3 = observableArrayList;
                            str2 = str3;
                            str = str4;
                            observableArrayList2 = observableArrayList3;
                            j2 = j10;
                            filterUiType = filterUiTypeT0;
                            i5 = i10;
                            z = z5;
                            i4 = i7;
                            i3 = i11;
                            i2 = i9;
                        } else {
                            j7 = j2;
                        }
                        j8 = j7 & j5;
                        if (j8 != 0) {
                            if (fVar2 != null) {
                                observableBoolean = fVar2.C1;
                            } else {
                                observableBoolean = null;
                            }
                            i9 = i8;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            z3 = !z6;
                            if (j8 != 0) {
                                j9 = j7;
                            } else if (z6) {
                                j9 = j7 | j4;
                            } else {
                                j9 = j7 | 2048;
                            }
                        } else {
                            i9 = i8;
                            j9 = j7;
                            z3 = false;
                        }
                        if ((j9 & 1792) != 0) {
                            j10 = j9;
                            if (fVar2 != null) {
                                observableField = fVar2.J;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str4 = (String) observableField.e();
                            }
                        } else {
                            j10 = j9;
                        }
                        ObservableArrayList observableArrayList4 = observableArrayList;
                        str2 = str3;
                        str = str4;
                        observableArrayList2 = observableArrayList4;
                        j2 = j10;
                        filterUiType = filterUiTypeT0;
                        i5 = i10;
                        z = z5;
                        i4 = i7;
                        i3 = i11;
                        i2 = i9;
                    } else {
                        j3 = 1552;
                    }
                    if ((j2 & j6) != 0) {
                        if (fVar2 != null) {
                            observableInt = fVar2.G;
                        } else {
                            observableInt = null;
                        }
                        j7 = j2;
                        R(5, observableInt);
                        if (observableInt != null) {
                        }
                        j8 = j7 & j5;
                        if (j8 != 0) {
                            if (fVar2 != null) {
                                observableBoolean = fVar2.C1;
                            } else {
                                observableBoolean = null;
                            }
                            i9 = i8;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            z3 = !z6;
                            if (j8 != 0) {
                                j9 = j7;
                            } else if (z6) {
                                j9 = j7 | j4;
                            } else {
                                j9 = j7 | 2048;
                            }
                        } else {
                            i9 = i8;
                            j9 = j7;
                            z3 = false;
                        }
                        if ((j9 & 1792) != 0) {
                            j10 = j9;
                            if (fVar2 != null) {
                                observableField = fVar2.J;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str4 = (String) observableField.e();
                            }
                        } else {
                            j10 = j9;
                        }
                        ObservableArrayList observableArrayList5 = observableArrayList;
                        str2 = str3;
                        str = str4;
                        observableArrayList2 = observableArrayList5;
                        j2 = j10;
                        filterUiType = filterUiTypeT0;
                        i5 = i10;
                        z = z5;
                        i4 = i7;
                        i3 = i11;
                        i2 = i9;
                    } else {
                        j7 = j2;
                    }
                    j8 = j7 & j5;
                    if (j8 != 0) {
                        if (fVar2 != null) {
                            observableBoolean = fVar2.C1;
                        } else {
                            observableBoolean = null;
                        }
                        i9 = i8;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        z3 = !z6;
                        if (j8 != 0) {
                            j9 = j7;
                        } else if (z6) {
                            j9 = j7 | j4;
                        } else {
                            j9 = j7 | 2048;
                        }
                    } else {
                        i9 = i8;
                        j9 = j7;
                        z3 = false;
                    }
                    if ((j9 & 1792) != 0) {
                        j10 = j9;
                        if (fVar2 != null) {
                            observableField = fVar2.J;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        }
                    } else {
                        j10 = j9;
                    }
                    ObservableArrayList observableArrayList6 = observableArrayList;
                    str2 = str3;
                    str = str4;
                    observableArrayList2 = observableArrayList6;
                    j2 = j10;
                    filterUiType = filterUiTypeT0;
                    i5 = i10;
                    z = z5;
                    i4 = i7;
                    i3 = i11;
                    i2 = i9;
                } else {
                    j6 = 1568;
                }
                if ((j2 & 1536) != 0) {
                    fVar = null;
                    eVar = null;
                } else {
                    fVar = null;
                    eVar = null;
                }
                if ((j2 & 1552) != 0) {
                    j3 = 1552;
                    if (fVar2 != null) {
                        observableInt2 = fVar2.E;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (fVar2 != null) {
                            observableInt = fVar2.G;
                        } else {
                            observableInt = null;
                        }
                        j7 = j2;
                        R(5, observableInt);
                        if (observableInt != null) {
                        }
                        j8 = j7 & j5;
                        if (j8 != 0) {
                            if (fVar2 != null) {
                                observableBoolean = fVar2.C1;
                            } else {
                                observableBoolean = null;
                            }
                            i9 = i8;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            z3 = !z6;
                            if (j8 != 0) {
                                j9 = j7;
                            } else if (z6) {
                                j9 = j7 | j4;
                            } else {
                                j9 = j7 | 2048;
                            }
                        } else {
                            i9 = i8;
                            j9 = j7;
                            z3 = false;
                        }
                        if ((j9 & 1792) != 0) {
                            j10 = j9;
                            if (fVar2 != null) {
                                observableField = fVar2.J;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str4 = (String) observableField.e();
                            }
                        } else {
                            j10 = j9;
                        }
                        ObservableArrayList observableArrayList7 = observableArrayList;
                        str2 = str3;
                        str = str4;
                        observableArrayList2 = observableArrayList7;
                        j2 = j10;
                        filterUiType = filterUiTypeT0;
                        i5 = i10;
                        z = z5;
                        i4 = i7;
                        i3 = i11;
                        i2 = i9;
                    } else {
                        j7 = j2;
                    }
                    j8 = j7 & j5;
                    if (j8 != 0) {
                        if (fVar2 != null) {
                            observableBoolean = fVar2.C1;
                        } else {
                            observableBoolean = null;
                        }
                        i9 = i8;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        z3 = !z6;
                        if (j8 != 0) {
                            j9 = j7;
                        } else if (z6) {
                            j9 = j7 | j4;
                        } else {
                            j9 = j7 | 2048;
                        }
                    } else {
                        i9 = i8;
                        j9 = j7;
                        z3 = false;
                    }
                    if ((j9 & 1792) != 0) {
                        j10 = j9;
                        if (fVar2 != null) {
                            observableField = fVar2.J;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        }
                    } else {
                        j10 = j9;
                    }
                    ObservableArrayList observableArrayList8 = observableArrayList;
                    str2 = str3;
                    str = str4;
                    observableArrayList2 = observableArrayList8;
                    j2 = j10;
                    filterUiType = filterUiTypeT0;
                    i5 = i10;
                    z = z5;
                    i4 = i7;
                    i3 = i11;
                    i2 = i9;
                } else {
                    j3 = 1552;
                }
                if ((j2 & j6) != 0) {
                    if (fVar2 != null) {
                        observableInt = fVar2.G;
                    } else {
                        observableInt = null;
                    }
                    j7 = j2;
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                    j8 = j7 & j5;
                    if (j8 != 0) {
                        if (fVar2 != null) {
                            observableBoolean = fVar2.C1;
                        } else {
                            observableBoolean = null;
                        }
                        i9 = i8;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        z3 = !z6;
                        if (j8 != 0) {
                            j9 = j7;
                        } else if (z6) {
                            j9 = j7 | j4;
                        } else {
                            j9 = j7 | 2048;
                        }
                    } else {
                        i9 = i8;
                        j9 = j7;
                        z3 = false;
                    }
                    if ((j9 & 1792) != 0) {
                        j10 = j9;
                        if (fVar2 != null) {
                            observableField = fVar2.J;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        }
                    } else {
                        j10 = j9;
                    }
                    ObservableArrayList observableArrayList9 = observableArrayList;
                    str2 = str3;
                    str = str4;
                    observableArrayList2 = observableArrayList9;
                    j2 = j10;
                    filterUiType = filterUiTypeT0;
                    i5 = i10;
                    z = z5;
                    i4 = i7;
                    i3 = i11;
                    i2 = i9;
                } else {
                    j7 = j2;
                }
                j8 = j7 & j5;
                if (j8 != 0) {
                    if (fVar2 != null) {
                        observableBoolean = fVar2.C1;
                    } else {
                        observableBoolean = null;
                    }
                    i9 = i8;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    z3 = !z6;
                    if (j8 != 0) {
                        j9 = j7;
                    } else if (z6) {
                        j9 = j7 | j4;
                    } else {
                        j9 = j7 | 2048;
                    }
                } else {
                    i9 = i8;
                    j9 = j7;
                    z3 = false;
                }
                if ((j9 & 1792) != 0) {
                    j10 = j9;
                    if (fVar2 != null) {
                        observableField = fVar2.J;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    }
                } else {
                    j10 = j9;
                }
                ObservableArrayList observableArrayList10 = observableArrayList;
                str2 = str3;
                str = str4;
                observableArrayList2 = observableArrayList10;
                j2 = j10;
                filterUiType = filterUiTypeT0;
                i5 = i10;
                z = z5;
                i4 = i7;
                i3 = i11;
                i2 = i9;
            } else {
                i7 = 0;
            }
            if ((j2 & 1600) != 0) {
                if (fVar2 != null) {
                    filterUiTypeT0 = fVar2.T0();
                    j4 = 4096;
                    z2 = fVar2.F;
                    str3 = fVar2.D;
                    j5 = 1728;
                    observableArrayList = fVar2.U;
                } else {
                    j4 = 4096;
                    j5 = 1728;
                    filterUiTypeT0 = null;
                    str3 = null;
                    observableArrayList = null;
                    z2 = false;
                }
                T(6, observableArrayList);
            } else {
                j4 = 4096;
                j5 = 1728;
                filterUiTypeT0 = null;
                str3 = null;
                observableArrayList = null;
                z2 = false;
            }
            if ((j2 & 1544) != 0) {
                if (fVar2 != null) {
                    observableIntA1 = fVar2.a1();
                } else {
                    observableIntA1 = null;
                }
                j6 = 1568;
                R(3, observableIntA1);
                if (observableIntA1 != null) {
                }
                if ((j2 & 1536) != 0) {
                    fVar = null;
                    eVar = null;
                } else {
                    fVar = null;
                    eVar = null;
                }
                if ((j2 & 1552) != 0) {
                    j3 = 1552;
                    if (fVar2 != null) {
                        observableInt2 = fVar2.E;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (fVar2 != null) {
                            observableInt = fVar2.G;
                        } else {
                            observableInt = null;
                        }
                        j7 = j2;
                        R(5, observableInt);
                        if (observableInt != null) {
                        }
                        j8 = j7 & j5;
                        if (j8 != 0) {
                            if (fVar2 != null) {
                                observableBoolean = fVar2.C1;
                            } else {
                                observableBoolean = null;
                            }
                            i9 = i8;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            z3 = !z6;
                            if (j8 != 0) {
                                j9 = j7;
                            } else if (z6) {
                                j9 = j7 | j4;
                            } else {
                                j9 = j7 | 2048;
                            }
                        } else {
                            i9 = i8;
                            j9 = j7;
                            z3 = false;
                        }
                        if ((j9 & 1792) != 0) {
                            j10 = j9;
                            if (fVar2 != null) {
                                observableField = fVar2.J;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str4 = (String) observableField.e();
                            }
                        } else {
                            j10 = j9;
                        }
                        ObservableArrayList observableArrayList11 = observableArrayList;
                        str2 = str3;
                        str = str4;
                        observableArrayList2 = observableArrayList11;
                        j2 = j10;
                        filterUiType = filterUiTypeT0;
                        i5 = i10;
                        z = z5;
                        i4 = i7;
                        i3 = i11;
                        i2 = i9;
                    } else {
                        j7 = j2;
                    }
                    j8 = j7 & j5;
                    if (j8 != 0) {
                        if (fVar2 != null) {
                            observableBoolean = fVar2.C1;
                        } else {
                            observableBoolean = null;
                        }
                        i9 = i8;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        z3 = !z6;
                        if (j8 != 0) {
                            j9 = j7;
                        } else if (z6) {
                            j9 = j7 | j4;
                        } else {
                            j9 = j7 | 2048;
                        }
                    } else {
                        i9 = i8;
                        j9 = j7;
                        z3 = false;
                    }
                    if ((j9 & 1792) != 0) {
                        j10 = j9;
                        if (fVar2 != null) {
                            observableField = fVar2.J;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        }
                    } else {
                        j10 = j9;
                    }
                    ObservableArrayList observableArrayList12 = observableArrayList;
                    str2 = str3;
                    str = str4;
                    observableArrayList2 = observableArrayList12;
                    j2 = j10;
                    filterUiType = filterUiTypeT0;
                    i5 = i10;
                    z = z5;
                    i4 = i7;
                    i3 = i11;
                    i2 = i9;
                } else {
                    j3 = 1552;
                }
                if ((j2 & j6) != 0) {
                    if (fVar2 != null) {
                        observableInt = fVar2.G;
                    } else {
                        observableInt = null;
                    }
                    j7 = j2;
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                    j8 = j7 & j5;
                    if (j8 != 0) {
                        if (fVar2 != null) {
                            observableBoolean = fVar2.C1;
                        } else {
                            observableBoolean = null;
                        }
                        i9 = i8;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        z3 = !z6;
                        if (j8 != 0) {
                            j9 = j7;
                        } else if (z6) {
                            j9 = j7 | j4;
                        } else {
                            j9 = j7 | 2048;
                        }
                    } else {
                        i9 = i8;
                        j9 = j7;
                        z3 = false;
                    }
                    if ((j9 & 1792) != 0) {
                        j10 = j9;
                        if (fVar2 != null) {
                            observableField = fVar2.J;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        }
                    } else {
                        j10 = j9;
                    }
                    ObservableArrayList observableArrayList13 = observableArrayList;
                    str2 = str3;
                    str = str4;
                    observableArrayList2 = observableArrayList13;
                    j2 = j10;
                    filterUiType = filterUiTypeT0;
                    i5 = i10;
                    z = z5;
                    i4 = i7;
                    i3 = i11;
                    i2 = i9;
                } else {
                    j7 = j2;
                }
                j8 = j7 & j5;
                if (j8 != 0) {
                    if (fVar2 != null) {
                        observableBoolean = fVar2.C1;
                    } else {
                        observableBoolean = null;
                    }
                    i9 = i8;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    z3 = !z6;
                    if (j8 != 0) {
                        j9 = j7;
                    } else if (z6) {
                        j9 = j7 | j4;
                    } else {
                        j9 = j7 | 2048;
                    }
                } else {
                    i9 = i8;
                    j9 = j7;
                    z3 = false;
                }
                if ((j9 & 1792) != 0) {
                    j10 = j9;
                    if (fVar2 != null) {
                        observableField = fVar2.J;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    }
                } else {
                    j10 = j9;
                }
                ObservableArrayList observableArrayList14 = observableArrayList;
                str2 = str3;
                str = str4;
                observableArrayList2 = observableArrayList14;
                j2 = j10;
                filterUiType = filterUiTypeT0;
                i5 = i10;
                z = z5;
                i4 = i7;
                i3 = i11;
                i2 = i9;
            } else {
                j6 = 1568;
            }
            if ((j2 & 1536) != 0) {
                fVar = null;
                eVar = null;
            } else {
                fVar = null;
                eVar = null;
            }
            if ((j2 & 1552) != 0) {
                j3 = 1552;
                if (fVar2 != null) {
                    observableInt2 = fVar2.E;
                } else {
                    observableInt2 = null;
                }
                R(4, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j2 & j6) != 0) {
                    if (fVar2 != null) {
                        observableInt = fVar2.G;
                    } else {
                        observableInt = null;
                    }
                    j7 = j2;
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                    j8 = j7 & j5;
                    if (j8 != 0) {
                        if (fVar2 != null) {
                            observableBoolean = fVar2.C1;
                        } else {
                            observableBoolean = null;
                        }
                        i9 = i8;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        z3 = !z6;
                        if (j8 != 0) {
                            j9 = j7;
                        } else if (z6) {
                            j9 = j7 | j4;
                        } else {
                            j9 = j7 | 2048;
                        }
                    } else {
                        i9 = i8;
                        j9 = j7;
                        z3 = false;
                    }
                    if ((j9 & 1792) != 0) {
                        j10 = j9;
                        if (fVar2 != null) {
                            observableField = fVar2.J;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        }
                    } else {
                        j10 = j9;
                    }
                    ObservableArrayList observableArrayList15 = observableArrayList;
                    str2 = str3;
                    str = str4;
                    observableArrayList2 = observableArrayList15;
                    j2 = j10;
                    filterUiType = filterUiTypeT0;
                    i5 = i10;
                    z = z5;
                    i4 = i7;
                    i3 = i11;
                    i2 = i9;
                } else {
                    j7 = j2;
                }
                j8 = j7 & j5;
                if (j8 != 0) {
                    if (fVar2 != null) {
                        observableBoolean = fVar2.C1;
                    } else {
                        observableBoolean = null;
                    }
                    i9 = i8;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    z3 = !z6;
                    if (j8 != 0) {
                        j9 = j7;
                    } else if (z6) {
                        j9 = j7 | j4;
                    } else {
                        j9 = j7 | 2048;
                    }
                } else {
                    i9 = i8;
                    j9 = j7;
                    z3 = false;
                }
                if ((j9 & 1792) != 0) {
                    j10 = j9;
                    if (fVar2 != null) {
                        observableField = fVar2.J;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    }
                } else {
                    j10 = j9;
                }
                ObservableArrayList observableArrayList16 = observableArrayList;
                str2 = str3;
                str = str4;
                observableArrayList2 = observableArrayList16;
                j2 = j10;
                filterUiType = filterUiTypeT0;
                i5 = i10;
                z = z5;
                i4 = i7;
                i3 = i11;
                i2 = i9;
            } else {
                j3 = 1552;
            }
            if ((j2 & j6) != 0) {
                if (fVar2 != null) {
                    observableInt = fVar2.G;
                } else {
                    observableInt = null;
                }
                j7 = j2;
                R(5, observableInt);
                if (observableInt != null) {
                }
                j8 = j7 & j5;
                if (j8 != 0) {
                    if (fVar2 != null) {
                        observableBoolean = fVar2.C1;
                    } else {
                        observableBoolean = null;
                    }
                    i9 = i8;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    z3 = !z6;
                    if (j8 != 0) {
                        j9 = j7;
                    } else if (z6) {
                        j9 = j7 | j4;
                    } else {
                        j9 = j7 | 2048;
                    }
                } else {
                    i9 = i8;
                    j9 = j7;
                    z3 = false;
                }
                if ((j9 & 1792) != 0) {
                    j10 = j9;
                    if (fVar2 != null) {
                        observableField = fVar2.J;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    }
                } else {
                    j10 = j9;
                }
                ObservableArrayList observableArrayList17 = observableArrayList;
                str2 = str3;
                str = str4;
                observableArrayList2 = observableArrayList17;
                j2 = j10;
                filterUiType = filterUiTypeT0;
                i5 = i10;
                z = z5;
                i4 = i7;
                i3 = i11;
                i2 = i9;
            } else {
                j7 = j2;
            }
            j8 = j7 & j5;
            if (j8 != 0) {
                if (fVar2 != null) {
                    observableBoolean = fVar2.C1;
                } else {
                    observableBoolean = null;
                }
                i9 = i8;
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z6 = observableBoolean.b;
                } else {
                    z6 = false;
                }
                z3 = !z6;
                if (j8 != 0) {
                    j9 = j7;
                } else if (z6) {
                    j9 = j7 | j4;
                } else {
                    j9 = j7 | 2048;
                }
            } else {
                i9 = i8;
                j9 = j7;
                z3 = false;
            }
            if ((j9 & 1792) != 0) {
                j10 = j9;
                if (fVar2 != null) {
                    observableField = fVar2.J;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                }
            } else {
                j10 = j9;
            }
            ObservableArrayList observableArrayList18 = observableArrayList;
            str2 = str3;
            str = str4;
            observableArrayList2 = observableArrayList18;
            j2 = j10;
            filterUiType = filterUiTypeT0;
            i5 = i10;
            z = z5;
            i4 = i7;
            i3 = i11;
            i2 = i9;
        } else {
            j3 = 1552;
            j4 = 4096;
            j5 = 1728;
            j6 = 1568;
            str = null;
            str2 = null;
            fVar = null;
            eVar = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z = false;
            i5 = 0;
            z2 = false;
            i6 = 0;
            z3 = false;
            filterUiType = null;
        }
        if ((j2 & j4) != 0) {
            ObservableArrayList observableArrayList19 = fVar2 != null ? fVar2.U : observableArrayList2;
            T(6, observableArrayList19);
            z4 = !(observableArrayList19 != null ? observableArrayList19.isEmpty() : false);
            observableArrayList2 = observableArrayList19;
        } else {
            z4 = false;
        }
        long j11 = j2 & j5;
        boolean z7 = j11 != 0 ? z3 ? z4 : false : false;
        if ((j2 & j3) != 0) {
            v.F(this.w, i3);
        }
        if ((j2 & 1544) != 0) {
            v.A(this.w, i6);
        }
        if ((j2 & 1537) != 0) {
            this.w.setTooltipVisibility(z);
        }
        if (j11 != 0) {
            com.facebook.appevents.c.z0(this.w, z7);
        }
        if ((j2 & j6) != 0) {
            this.w.b.o.f(i2);
        }
        if ((j2 & 1536) != 0) {
            this.w.setAnalyticsImpressionHandler(fVar);
            FilterGroup filterGroup = this.w;
            WeakHashMap weakHashMap = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            filterGroup.getClass();
            if (eVar != null) {
                filterGroup.setOnScrollListener(eVar);
            }
        }
        if ((j2 & 1792) != 0) {
            FilterGroup filterGroup2 = this.w;
            WeakHashMap weakHashMap2 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            filterGroup2.getClass();
            filterGroup2.setCheckFilterId(str);
        }
        if ((j2 & 1600) != 0) {
            FilterGroup filterGroup3 = this.w;
            WeakHashMap weakHashMap3 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            filterGroup3.getClass();
            if (observableArrayList2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : observableArrayList2) {
                    if (obj instanceof u) {
                        arrayList.add(obj);
                    }
                }
                if (filterUiType == null) {
                    filterUiType = FilterUiType.Old;
                }
                filterGroup3.l(arrayList, str2, filterUiType, z2);
            }
        }
        if ((j2 & 1542) != 0) {
            FilterGroup filterGroup4 = this.w;
            WeakHashMap weakHashMap4 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            filterGroup4.getClass();
            in.swiggy.android.filtergroup.b bVar = filterGroup4.b;
            bVar.f50696j.f(i4);
            bVar.f50696j.b();
            bVar.f50697k.f(i5);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = FileUtils.ONE_KB;
        }
        C();
    }
}
