package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.track.v4.data.mapwidget.model.MapOverlayCalloutStyle;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends androidx.databinding.z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final View A;
    public final ImageView B;
    public final s C;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.g D;
    public final DlsTextView E;
    public final LinearLayout F;
    public final LinearLayout G;
    public long H;
    public final s w;
    public final s x;
    public final ConstraintLayout y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        I = zVar;
        zVar.Q(3, new String[]{"map_overlay_item"}, new int[]{6}, new int[]{in.swiggy.android.track.k.map_overlay_item});
        zVar.Q(4, new String[]{"map_overlay_item"}, new int[]{8}, new int[]{in.swiggy.android.track.k.map_overlay_item});
        zVar.Q(5, new String[]{"map_overlay_item"}, new int[]{7}, new int[]{in.swiggy.android.track.k.map_overlay_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.overlay_main_text_heading, 9);
        sparseIntArray.put(in.swiggy.android.track.j.overlay_main_divider, 10);
        sparseIntArray.put(in.swiggy.android.track.j.overlay_divider, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, I, J);
        s sVar = (s) objArrX[6];
        s sVar2 = (s) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[11];
        View view3 = (View) objArrX[10];
        ImageView imageView = (ImageView) objArrX[1];
        s sVar3 = (s) objArrX[8];
        this.w = sVar;
        this.x = sVar2;
        this.y = constraintLayout;
        this.z = view2;
        this.A = view3;
        this.B = imageView;
        this.C = sVar3;
        this.H = -1L;
        if (sVar != null) {
            sVar.f10148k = this;
        }
        if (sVar2 != null) {
            sVar2.f10148k = this;
        }
        constraintLayout.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.E = dlsTextView;
        dlsTextView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        this.F = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[4];
        this.G = linearLayout2;
        linearLayout2.setTag(null);
        ((LinearLayout) objArrX[5]).setTag(null);
        imageView.setTag(null);
        if (sVar3 != null) {
            sVar3.f10148k = this;
        }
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 512;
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
        this.x.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.track.v4.viewmodels.widgetvm.g) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.widgetvm.g gVar) {
        this.D = gVar;
        synchronized (this) {
            this.H |= FileUtils.ONE_KB;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x010c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar;
        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar2;
        in.swiggy.android.dls.span.e eVar;
        boolean z3;
        String str;
        Boolean bool;
        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar3;
        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar4;
        in.swiggy.android.dls.span.e eVar2;
        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar5;
        boolean z4;
        boolean z5;
        String str2;
        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar6;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        MapOverlayCalloutStyle mapOverlayCalloutStyle;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.g gVar = this.D;
        if ((3821 & j2) != 0) {
            if ((j2 & 3073) == 0) {
                fVar4 = null;
            } else {
                ObservableField observableField5 = gVar != null ? gVar.f67704i : null;
                R(0, observableField5);
                if (observableField5 != null) {
                    fVar4 = (in.swiggy.android.track.v4.viewmodels.widgetvm.f) observableField5.e();
                } else {
                    fVar4 = null;
                }
            }
            if ((j2 & 3076) == 0) {
                eVar2 = null;
            } else {
                ObservableField observableField6 = gVar != null ? gVar.f67701f : null;
                R(2, observableField6);
                if (observableField6 != null) {
                    eVar2 = (in.swiggy.android.dls.span.e) observableField6.e();
                } else {
                    eVar2 = null;
                }
            }
            if ((j2 & 3080) != 0) {
                ObservableField observableField7 = gVar != null ? gVar.f67705j : null;
                j4 = 3584;
                R(3, observableField7);
                fVar5 = observableField7 != null ? (in.swiggy.android.track.v4.viewmodels.widgetvm.f) observableField7.e() : null;
                if ((j2 & 3104) != 0) {
                    if (gVar != null) {
                        observableField4 = gVar.f67707l;
                    } else {
                        observableField4 = null;
                    }
                    R(5, observableField4);
                    if (observableField4 != null) {
                        mapOverlayCalloutStyle = (MapOverlayCalloutStyle) observableField4.e();
                    } else {
                        mapOverlayCalloutStyle = null;
                    }
                    if (mapOverlayCalloutStyle == MapOverlayCalloutStyle.SIDE_BY_SIDE_CALLOUT_STYLE) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    j5 = 3200;
                    if (mapOverlayCalloutStyle == MapOverlayCalloutStyle.VERTICAL_CALLOUT_STYLE) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = mapOverlayCalloutStyle != MapOverlayCalloutStyle.NO_CALLOUT_STYLE;
                    if ((j2 & 3136) == 0) {
                        str2 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.f67702g;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            str2 = (String) observableField3.e();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.f67706k;
                        } else {
                            observableField2 = null;
                        }
                        j3 = 3136;
                        R(7, observableField2);
                        fVar6 = observableField2 != null ? (in.swiggy.android.track.v4.viewmodels.widgetvm.f) observableField2.e() : null;
                        if ((j2 & j4) == 0) {
                            String str3 = str2;
                            eVar = eVar2;
                            z2 = z4;
                            str = str3;
                            in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar7 = fVar4;
                            fVar2 = fVar5;
                            fVar = fVar7;
                            fVar3 = fVar6;
                            z = z5;
                            bool = null;
                        } else {
                            if (gVar != null) {
                                observableField = gVar.f67703h;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                String str4 = str2;
                                eVar = eVar2;
                                z2 = z4;
                                str = str4;
                                in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar8 = fVar4;
                                fVar2 = fVar5;
                                fVar = fVar8;
                                fVar3 = fVar6;
                                bool = (Boolean) observableField.e();
                                z = z5;
                            } else {
                                String str5 = str2;
                                eVar = eVar2;
                                z2 = z4;
                                str = str5;
                                in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar9 = fVar4;
                                fVar2 = fVar5;
                                fVar = fVar9;
                                fVar3 = fVar6;
                                z = z5;
                                bool = null;
                            }
                        }
                    } else {
                        j3 = 3136;
                    }
                    if ((j2 & j4) == 0) {
                        String str6 = str2;
                        eVar = eVar2;
                        z2 = z4;
                        str = str6;
                        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar10 = fVar4;
                        fVar2 = fVar5;
                        fVar = fVar10;
                        fVar3 = fVar6;
                        z = z5;
                        bool = null;
                    } else {
                        if (gVar != null) {
                            observableField = gVar.f67703h;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            String str7 = str2;
                            eVar = eVar2;
                            z2 = z4;
                            str = str7;
                            in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar11 = fVar4;
                            fVar2 = fVar5;
                            fVar = fVar11;
                            fVar3 = fVar6;
                            bool = (Boolean) observableField.e();
                            z = z5;
                        } else {
                            String str8 = str2;
                            eVar = eVar2;
                            z2 = z4;
                            str = str8;
                            in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar12 = fVar4;
                            fVar2 = fVar5;
                            fVar = fVar12;
                            fVar3 = fVar6;
                            z = z5;
                            bool = null;
                        }
                    }
                } else {
                    j5 = 3200;
                    z3 = false;
                    z4 = false;
                }
                if ((j2 & 3136) == 0) {
                    str2 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.f67702g;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        str2 = (String) observableField3.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.f67706k;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 3136;
                    R(7, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j4) == 0) {
                        String str9 = str2;
                        eVar = eVar2;
                        z2 = z4;
                        str = str9;
                        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar13 = fVar4;
                        fVar2 = fVar5;
                        fVar = fVar13;
                        fVar3 = fVar6;
                        z = z5;
                        bool = null;
                    } else {
                        if (gVar != null) {
                            observableField = gVar.f67703h;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            String str10 = str2;
                            eVar = eVar2;
                            z2 = z4;
                            str = str10;
                            in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar14 = fVar4;
                            fVar2 = fVar5;
                            fVar = fVar14;
                            fVar3 = fVar6;
                            bool = (Boolean) observableField.e();
                            z = z5;
                        } else {
                            String str11 = str2;
                            eVar = eVar2;
                            z2 = z4;
                            str = str11;
                            in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar15 = fVar4;
                            fVar2 = fVar5;
                            fVar = fVar15;
                            fVar3 = fVar6;
                            z = z5;
                            bool = null;
                        }
                    }
                } else {
                    j3 = 3136;
                }
                if ((j2 & j4) == 0) {
                    String str12 = str2;
                    eVar = eVar2;
                    z2 = z4;
                    str = str12;
                    in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar16 = fVar4;
                    fVar2 = fVar5;
                    fVar = fVar16;
                    fVar3 = fVar6;
                    z = z5;
                    bool = null;
                } else {
                    if (gVar != null) {
                        observableField = gVar.f67703h;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        String str13 = str2;
                        eVar = eVar2;
                        z2 = z4;
                        str = str13;
                        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar17 = fVar4;
                        fVar2 = fVar5;
                        fVar = fVar17;
                        fVar3 = fVar6;
                        bool = (Boolean) observableField.e();
                        z = z5;
                    } else {
                        String str14 = str2;
                        eVar = eVar2;
                        z2 = z4;
                        str = str14;
                        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar18 = fVar4;
                        fVar2 = fVar5;
                        fVar = fVar18;
                        fVar3 = fVar6;
                        z = z5;
                        bool = null;
                    }
                }
            } else {
                j4 = 3584;
            }
            if ((j2 & 3104) != 0) {
                if (gVar != null) {
                    observableField4 = gVar.f67707l;
                } else {
                    observableField4 = null;
                }
                R(5, observableField4);
                if (observableField4 != null) {
                    mapOverlayCalloutStyle = (MapOverlayCalloutStyle) observableField4.e();
                } else {
                    mapOverlayCalloutStyle = null;
                }
                if (mapOverlayCalloutStyle == MapOverlayCalloutStyle.SIDE_BY_SIDE_CALLOUT_STYLE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                j5 = 3200;
                if (mapOverlayCalloutStyle == MapOverlayCalloutStyle.VERTICAL_CALLOUT_STYLE) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (mapOverlayCalloutStyle != MapOverlayCalloutStyle.NO_CALLOUT_STYLE) {
                }
                if ((j2 & 3136) == 0) {
                    str2 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.f67702g;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        str2 = (String) observableField3.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.f67706k;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 3136;
                    R(7, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j4) == 0) {
                        String str15 = str2;
                        eVar = eVar2;
                        z2 = z4;
                        str = str15;
                        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar19 = fVar4;
                        fVar2 = fVar5;
                        fVar = fVar19;
                        fVar3 = fVar6;
                        z = z5;
                        bool = null;
                    } else {
                        if (gVar != null) {
                            observableField = gVar.f67703h;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            String str16 = str2;
                            eVar = eVar2;
                            z2 = z4;
                            str = str16;
                            in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar110 = fVar4;
                            fVar2 = fVar5;
                            fVar = fVar110;
                            fVar3 = fVar6;
                            bool = (Boolean) observableField.e();
                            z = z5;
                        } else {
                            String str17 = str2;
                            eVar = eVar2;
                            z2 = z4;
                            str = str17;
                            in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar111 = fVar4;
                            fVar2 = fVar5;
                            fVar = fVar111;
                            fVar3 = fVar6;
                            z = z5;
                            bool = null;
                        }
                    }
                } else {
                    j3 = 3136;
                }
                if ((j2 & j4) == 0) {
                    String str18 = str2;
                    eVar = eVar2;
                    z2 = z4;
                    str = str18;
                    in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar112 = fVar4;
                    fVar2 = fVar5;
                    fVar = fVar112;
                    fVar3 = fVar6;
                    z = z5;
                    bool = null;
                } else {
                    if (gVar != null) {
                        observableField = gVar.f67703h;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        String str19 = str2;
                        eVar = eVar2;
                        z2 = z4;
                        str = str19;
                        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar113 = fVar4;
                        fVar2 = fVar5;
                        fVar = fVar113;
                        fVar3 = fVar6;
                        bool = (Boolean) observableField.e();
                        z = z5;
                    } else {
                        String str110 = str2;
                        eVar = eVar2;
                        z2 = z4;
                        str = str110;
                        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar114 = fVar4;
                        fVar2 = fVar5;
                        fVar = fVar114;
                        fVar3 = fVar6;
                        z = z5;
                        bool = null;
                    }
                }
            } else {
                j5 = 3200;
                z3 = false;
                z4 = false;
            }
            if ((j2 & 3136) == 0) {
                str2 = null;
            } else {
                if (gVar != null) {
                    observableField3 = gVar.f67702g;
                } else {
                    observableField3 = null;
                }
                R(6, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (gVar != null) {
                    observableField2 = gVar.f67706k;
                } else {
                    observableField2 = null;
                }
                j3 = 3136;
                R(7, observableField2);
                if (observableField2 != null) {
                }
                if ((j2 & j4) == 0) {
                    String str111 = str2;
                    eVar = eVar2;
                    z2 = z4;
                    str = str111;
                    in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar115 = fVar4;
                    fVar2 = fVar5;
                    fVar = fVar115;
                    fVar3 = fVar6;
                    z = z5;
                    bool = null;
                } else {
                    if (gVar != null) {
                        observableField = gVar.f67703h;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        String str112 = str2;
                        eVar = eVar2;
                        z2 = z4;
                        str = str112;
                        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar116 = fVar4;
                        fVar2 = fVar5;
                        fVar = fVar116;
                        fVar3 = fVar6;
                        bool = (Boolean) observableField.e();
                        z = z5;
                    } else {
                        String str113 = str2;
                        eVar = eVar2;
                        z2 = z4;
                        str = str113;
                        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar117 = fVar4;
                        fVar2 = fVar5;
                        fVar = fVar117;
                        fVar3 = fVar6;
                        z = z5;
                        bool = null;
                    }
                }
            } else {
                j3 = 3136;
            }
            if ((j2 & j4) == 0) {
                String str114 = str2;
                eVar = eVar2;
                z2 = z4;
                str = str114;
                in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar118 = fVar4;
                fVar2 = fVar5;
                fVar = fVar118;
                fVar3 = fVar6;
                z = z5;
                bool = null;
            } else {
                if (gVar != null) {
                    observableField = gVar.f67703h;
                } else {
                    observableField = null;
                }
                R(9, observableField);
                if (observableField != null) {
                    String str115 = str2;
                    eVar = eVar2;
                    z2 = z4;
                    str = str115;
                    in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar119 = fVar4;
                    fVar2 = fVar5;
                    fVar = fVar119;
                    fVar3 = fVar6;
                    bool = (Boolean) observableField.e();
                    z = z5;
                } else {
                    String str116 = str2;
                    eVar = eVar2;
                    z2 = z4;
                    str = str116;
                    in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar1110 = fVar4;
                    fVar2 = fVar5;
                    fVar = fVar1110;
                    fVar3 = fVar6;
                    z = z5;
                    bool = null;
                }
            }
        } else {
            j3 = 3136;
            j4 = 3584;
            j5 = 3200;
            z = false;
            z2 = false;
            fVar = null;
            fVar2 = null;
            eVar = null;
            z3 = false;
            str = null;
            bool = null;
            fVar3 = null;
        }
        if ((j2 & 3104) != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z2);
            com.facebook.appevents.c.z0(this.F, z);
            com.facebook.appevents.c.z0(this.G, z3);
        }
        if ((j2 & 3073) != 0) {
            this.w.Z(fVar);
        }
        if ((j2 & 3080) != 0) {
            this.x.Z(fVar2);
        }
        if ((j2 & 3076) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.E, eVar);
        }
        if ((j2 & j3) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.B, str);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.e(this.B, bool);
        }
        if ((j2 & j5) != 0) {
            this.C.Z(fVar3);
        }
        this.w.h();
        this.x.h();
        this.C.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.w.p() || this.x.p() || this.C.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 2048L;
        }
        this.w.t();
        this.x.t();
        this.C.t();
        C();
    }
}
