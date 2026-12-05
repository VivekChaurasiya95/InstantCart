package in.swiggy.android.commonapp.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.i1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopupPosition;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class w1 extends androidx.databinding.z {
    public static final SparseIntArray O;
    public final FrameLayout A;
    public final DlsIcon B;
    public final DlsIcon C;
    public final LinearLayoutCompat D;
    public final LinearLayout E;
    public final ComposeView F;
    public final ConstraintLayout G;
    public final FrameLayout H;
    public final FrameLayout I;
    public final FrameLayout J;
    public final DlsIcon K;
    public final StyledPlayerView L;
    public in.swiggy.android.feature.homevideopopup.a M;
    public long N;
    public final DlsIcon w;
    public final FrameLayout x;
    public final ComposeView y;
    public final CardView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.card_view_video, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.video_view, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.closeIcon, 12);
        sparseIntArray.put(in.swiggy.android.commonapp.h.container_progress_bar, 13);
        sparseIntArray.put(in.swiggy.android.commonapp.h.audioIcon, 14);
        sparseIntArray.put(in.swiggy.android.commonapp.h.expandIcon, 15);
        sparseIntArray.put(in.swiggy.android.commonapp.h.playPauseIcon, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 17, null, O);
        DlsIcon dlsIcon = (DlsIcon) objArrX[14];
        FrameLayout frameLayout = (FrameLayout) objArrX[7];
        ComposeView composeView = (ComposeView) objArrX[8];
        CardView cardView = (CardView) objArrX[10];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[2];
        DlsIcon dlsIcon2 = (DlsIcon) objArrX[12];
        DlsIcon dlsIcon3 = (DlsIcon) objArrX[4];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[13];
        ComposeView composeView2 = (ComposeView) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[0];
        FrameLayout frameLayout4 = (FrameLayout) objArrX[5];
        FrameLayout frameLayout5 = (FrameLayout) objArrX[9];
        DlsIcon dlsIcon4 = (DlsIcon) objArrX[16];
        StyledPlayerView styledPlayerView = (StyledPlayerView) objArrX[11];
        this.w = dlsIcon;
        this.x = frameLayout;
        this.y = composeView;
        this.z = cardView;
        this.A = frameLayout2;
        this.B = dlsIcon2;
        this.C = dlsIcon3;
        this.D = linearLayoutCompat;
        this.E = linearLayout;
        this.F = composeView2;
        this.G = constraintLayout;
        this.H = frameLayout3;
        this.I = frameLayout4;
        this.J = frameLayout5;
        this.K = dlsIcon4;
        this.L = styledPlayerView;
        this.N = -1L;
        frameLayout.setTag(null);
        composeView.setTag(null);
        frameLayout2.setTag(null);
        dlsIcon3.setTag(null);
        linearLayoutCompat.setTag(null);
        composeView2.setTag(null);
        constraintLayout.setTag(null);
        frameLayout3.setTag(null);
        frameLayout4.setTag(null);
        frameLayout5.setTag(null);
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
                    this.N |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4096;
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
        this.M = (in.swiggy.android.feature.homevideopopup.a) obj;
        synchronized (this) {
            this.N |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0135  */
    /* JADX WARN: Code duplicated, block: B:101:0x0138  */
    /* JADX WARN: Code duplicated, block: B:104:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0141  */
    /* JADX WARN: Code duplicated, block: B:107:0x0146  */
    /* JADX WARN: Code duplicated, block: B:110:0x014f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0156  */
    /* JADX WARN: Code duplicated, block: B:115:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0161  */
    /* JADX WARN: Code duplicated, block: B:118:0x0166  */
    /* JADX WARN: Code duplicated, block: B:121:0x016d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0170  */
    /* JADX WARN: Code duplicated, block: B:125:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0179  */
    /* JADX WARN: Code duplicated, block: B:127:0x017c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0184  */
    /* JADX WARN: Code duplicated, block: B:132:0x018a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0197  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:145:0x01de  */
    /* JADX WARN: Code duplicated, block: B:146:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:150:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x020d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0219  */
    /* JADX WARN: Code duplicated, block: B:154:0x021f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0236  */
    /* JADX WARN: Code duplicated, block: B:159:0x023a  */
    /* JADX WARN: Code duplicated, block: B:160:0x023d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0245  */
    /* JADX WARN: Code duplicated, block: B:164:0x026d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:181:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:184:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0302  */
    /* JADX WARN: Code duplicated, block: B:197:0x0307  */
    /* JADX WARN: Code duplicated, block: B:200:0x030e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x0310  */
    /* JADX WARN: Code duplicated, block: B:202:0x0313  */
    /* JADX WARN: Code duplicated, block: B:204:0x031a  */
    /* JADX WARN: Code duplicated, block: B:207:0x0323  */
    /* JADX WARN: Code duplicated, block: B:208:0x0330  */
    /* JADX WARN: Code duplicated, block: B:211:0x0338  */
    /* JADX WARN: Code duplicated, block: B:214:0x0344  */
    /* JADX WARN: Code duplicated, block: B:217:0x0354  */
    /* JADX WARN: Code duplicated, block: B:220:0x0369  */
    /* JADX WARN: Code duplicated, block: B:223:0x0388  */
    /* JADX WARN: Code duplicated, block: B:226:0x0398  */
    /* JADX WARN: Code duplicated, block: B:228:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:231:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:234:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:237:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:239:0x0405  */
    /* JADX WARN: Code duplicated, block: B:242:0x0412  */
    /* JADX WARN: Code duplicated, block: B:245:0x0421  */
    /* JADX WARN: Code duplicated, block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:79:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0108  */
    /* JADX WARN: Code duplicated, block: B:83:0x010b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:88:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:0x011e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0121  */
    /* JADX WARN: Code duplicated, block: B:95:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x012a  */
    /* JADX WARN: Code duplicated, block: B:97:0x012d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        in.swiggy.android.composer.dls.superbutton.a aVar;
        int i2;
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        in.swiggy.android.composer.dls.a aVar2;
        int i3;
        int i4;
        final float f6;
        boolean z3;
        ObservableBoolean observableBoolean;
        boolean z4;
        boolean z5;
        PopupPosition popupPosition;
        ObservableBoolean observableBoolean2;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j7;
        boolean z10;
        long j8;
        boolean z11;
        boolean z12;
        ObservableBoolean observableBoolean3;
        long j9;
        int i5;
        in.swiggy.android.composer.dls.a aVar3;
        boolean z13;
        long j10;
        boolean z14;
        ObservableBoolean observableBoolean4;
        boolean z15;
        PopupPosition popupPosition2;
        int i6;
        boolean z16;
        boolean z17;
        long j11;
        in.swiggy.android.composer.dls.superbutton.a aVar4;
        in.swiggy.android.composer.dls.superbutton.a aVar5;
        long j12;
        boolean z18;
        float dimension;
        float f7;
        boolean z19;
        ObservableBoolean observableBoolean5;
        float dimension2;
        float f8;
        long j13;
        ObservableInt observableInt;
        boolean z20;
        float dimension3;
        FrameLayout frameLayout;
        Resources resources;
        int i7;
        LinearLayoutCompat linearLayoutCompat;
        LinearLayoutCompat linearLayoutCompat2;
        float dimension4;
        FrameLayout frameLayout2;
        ObservableField observableField;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        ObservableInt observableInt2;
        ObservableField observableField2;
        ObservableFloat observableFloat;
        ObservableBoolean observableBoolean8;
        synchronized (this) {
            j2 = this.N;
            this.N = 0L;
        }
        in.swiggy.android.feature.homevideopopup.a aVar6 = this.M;
        if ((32767 & j2) != 0) {
            if ((j2 & 24577) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt3 = aVar6 != null ? aVar6.o : null;
                R(0, observableInt3);
                if (observableInt3 != null) {
                    i5 = observableInt3.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 24578) == 0) {
                aVar3 = null;
            } else {
                ObservableField observableField3 = aVar6 != null ? aVar6.A : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    aVar3 = (in.swiggy.android.composer.dls.a) observableField3.e();
                } else {
                    aVar3 = null;
                }
            }
            if ((j2 & 24580) != 0) {
                ObservableBoolean observableBoolean9 = aVar6 != null ? aVar6.q : null;
                j3 = 67108864;
                R(2, observableBoolean9);
                z13 = observableBoolean9 != null ? observableBoolean9.b : false;
                j10 = j2 & 26632;
                if (j10 != 0) {
                    if (aVar6 != null) {
                        observableBoolean8 = aVar6.f49127l;
                    } else {
                        observableBoolean8 = null;
                    }
                    j4 = 2785280;
                    R(3, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z14 = observableBoolean8.b;
                    } else {
                        z14 = false;
                    }
                    if (j10 != 0) {
                        if (z14) {
                            j2 |= 16777216;
                        } else {
                            j2 |= 8388608;
                        }
                    }
                } else {
                    j4 = 2785280;
                    z14 = false;
                }
                if ((j2 & 24592) != 0) {
                    if (aVar6 != null) {
                        observableBoolean4 = aVar6.f49126k;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(4, observableBoolean4);
                    z15 = observableBoolean4 != null ? observableBoolean4.b : false;
                    if ((j2 & 24864) != 0) {
                        if (aVar6 != null) {
                            observableField2 = aVar6.u;
                            j5 = 5570560;
                            observableFloat = aVar6.v;
                        } else {
                            j5 = 5570560;
                            observableField2 = null;
                            observableFloat = null;
                        }
                        R(5, observableField2);
                        R(8, observableFloat);
                        if (observableField2 != null) {
                            popupPosition2 = (PopupPosition) observableField2.e();
                        } else {
                            popupPosition2 = null;
                        }
                        if (observableFloat != null) {
                            f6 = observableFloat.b;
                        }
                        if ((j2 & 24640) == 0) {
                            i6 = 0;
                        } else {
                            if (aVar6 != null) {
                                observableInt2 = aVar6.f49128m;
                            } else {
                                observableInt2 = null;
                            }
                            R(6, observableInt2);
                            if (observableInt2 != null) {
                                i6 = observableInt2.b;
                            } else {
                                i6 = 0;
                            }
                        }
                        if ((j2 & 24704) == 0) {
                            z16 = false;
                        } else {
                            if (aVar6 != null) {
                                observableBoolean7 = aVar6.p;
                            } else {
                                observableBoolean7 = null;
                            }
                            R(7, observableBoolean7);
                            if (observableBoolean7 != null) {
                                z16 = observableBoolean7.b;
                            } else {
                                z16 = false;
                            }
                        }
                        if ((j2 & 25088) == 0) {
                            z17 = false;
                        } else {
                            if (aVar6 != null) {
                                observableBoolean6 = aVar6.f49124i;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(9, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z17 = observableBoolean6.b;
                            } else {
                                z17 = false;
                            }
                        }
                        if ((j2 & 25600) != 0) {
                            if (aVar6 != null) {
                                observableField = aVar6.z;
                            } else {
                                observableField = null;
                            }
                            j11 = j2;
                            R(10, observableField);
                            aVar4 = observableField != null ? (in.swiggy.android.composer.dls.superbutton.a) observableField.e() : null;
                            if ((j11 & 26640) != 0) {
                                if (aVar6 != null) {
                                    observableBoolean5 = aVar6.f49123h;
                                } else {
                                    observableBoolean5 = null;
                                }
                                R(11, observableBoolean5);
                                if (observableBoolean5 != null) {
                                    z20 = observableBoolean5.b;
                                } else {
                                    z20 = false;
                                }
                                if ((j11 & 26624) != 0) {
                                    if (z20) {
                                        j11 |= j5;
                                    } else {
                                        j11 |= j4;
                                    }
                                }
                                if ((j11 & 26624) != 0) {
                                    aVar5 = aVar4;
                                    frameLayout = this.A;
                                    if (z20) {
                                        resources = frameLayout.getResources();
                                        i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                                    } else {
                                        resources = frameLayout.getResources();
                                        i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                                    }
                                    dimension = resources.getDimension(i7);
                                    linearLayoutCompat = this.D;
                                    if (z20) {
                                        dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                    } else {
                                        dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                    }
                                    linearLayoutCompat2 = this.D;
                                    if (z20) {
                                        dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                                    } else {
                                        dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                                    }
                                    frameLayout2 = this.A;
                                    if (z20) {
                                        f8 = dimension4;
                                        dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                    } else {
                                        f8 = dimension4;
                                        dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                    }
                                } else {
                                    aVar5 = aVar4;
                                    observableBoolean5 = observableBoolean5;
                                    dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                boolean z21 = !z20;
                                if ((j11 & 26640) != 0) {
                                    if (z20) {
                                        j11 |= 33554432;
                                    } else {
                                        j11 |= j3;
                                    }
                                }
                                long j14 = j11;
                                f7 = dimension3;
                                z19 = z20;
                                z18 = z21;
                                j12 = j14;
                            } else {
                                aVar5 = aVar4;
                                j12 = j11;
                                z18 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                z19 = false;
                                observableBoolean5 = null;
                                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j12 & 28672) != 0) {
                                j13 = j12;
                                if (aVar6 != null) {
                                    observableInt = aVar6.n;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    boolean z22 = z15;
                                    i3 = i5;
                                    f2 = f7;
                                    z5 = z22;
                                    boolean z23 = z18;
                                    observableBoolean = observableBoolean4;
                                    f5 = f8;
                                    z6 = z23;
                                    aVar = aVar5;
                                    boolean z24 = z16;
                                    i2 = observableInt.b;
                                    z = z17;
                                    z3 = z13;
                                    f4 = dimension2;
                                    observableBoolean2 = observableBoolean5;
                                    j6 = j13;
                                    z7 = z19;
                                    popupPosition = popupPosition2;
                                    i4 = i6;
                                    f3 = dimension;
                                    z4 = z14;
                                    aVar2 = aVar3;
                                    z2 = z24;
                                }
                            } else {
                                j13 = j12;
                            }
                            boolean z25 = z15;
                            i3 = i5;
                            f2 = f7;
                            z5 = z25;
                            boolean z26 = z18;
                            observableBoolean = observableBoolean4;
                            f5 = f8;
                            z6 = z26;
                            z = z17;
                            aVar = aVar5;
                            z3 = z13;
                            f4 = dimension2;
                            observableBoolean2 = observableBoolean5;
                            j6 = j13;
                            z7 = z19;
                            popupPosition = popupPosition2;
                            i4 = i6;
                            f3 = dimension;
                            z4 = z14;
                            aVar2 = aVar3;
                            z2 = z16;
                            i2 = 0;
                        } else {
                            j11 = j2;
                        }
                        if ((j11 & 26640) != 0) {
                            if (aVar6 != null) {
                                observableBoolean5 = aVar6.f49123h;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(11, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z20 = observableBoolean5.b;
                            } else {
                                z20 = false;
                            }
                            if ((j11 & 26624) != 0) {
                                if (z20) {
                                    j11 |= j5;
                                } else {
                                    j11 |= j4;
                                }
                            }
                            if ((j11 & 26624) != 0) {
                                aVar5 = aVar4;
                                frameLayout = this.A;
                                if (z20) {
                                    resources = frameLayout.getResources();
                                    i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                                }
                                dimension = resources.getDimension(i7);
                                linearLayoutCompat = this.D;
                                if (z20) {
                                    dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                } else {
                                    dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                }
                                linearLayoutCompat2 = this.D;
                                if (z20) {
                                    dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                                } else {
                                    dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                                }
                                frameLayout2 = this.A;
                                if (z20) {
                                    f8 = dimension4;
                                    dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                } else {
                                    f8 = dimension4;
                                    dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                }
                            } else {
                                aVar5 = aVar4;
                                observableBoolean5 = observableBoolean5;
                                dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            boolean z27 = !z20;
                            if ((j11 & 26640) != 0) {
                                if (z20) {
                                    j11 |= j3;
                                } else {
                                    j11 |= 33554432;
                                }
                            }
                            long j15 = j11;
                            f7 = dimension3;
                            z19 = z20;
                            z18 = z27;
                            j12 = j15;
                        } else {
                            aVar5 = aVar4;
                            j12 = j11;
                            z18 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            z19 = false;
                            observableBoolean5 = null;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j12 & 28672) != 0) {
                            j13 = j12;
                            if (aVar6 != null) {
                                observableInt = aVar6.n;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                boolean z28 = z15;
                                i3 = i5;
                                f2 = f7;
                                z5 = z28;
                                boolean z29 = z18;
                                observableBoolean = observableBoolean4;
                                f5 = f8;
                                z6 = z29;
                                aVar = aVar5;
                                boolean z210 = z16;
                                i2 = observableInt.b;
                                z = z17;
                                z3 = z13;
                                f4 = dimension2;
                                observableBoolean2 = observableBoolean5;
                                j6 = j13;
                                z7 = z19;
                                popupPosition = popupPosition2;
                                i4 = i6;
                                f3 = dimension;
                                z4 = z14;
                                aVar2 = aVar3;
                                z2 = z210;
                            }
                        } else {
                            j13 = j12;
                        }
                        boolean z211 = z15;
                        i3 = i5;
                        f2 = f7;
                        z5 = z211;
                        boolean z212 = z18;
                        observableBoolean = observableBoolean4;
                        f5 = f8;
                        z6 = z212;
                        z = z17;
                        aVar = aVar5;
                        z3 = z13;
                        f4 = dimension2;
                        observableBoolean2 = observableBoolean5;
                        j6 = j13;
                        z7 = z19;
                        popupPosition = popupPosition2;
                        i4 = i6;
                        f3 = dimension;
                        z4 = z14;
                        aVar2 = aVar3;
                        z2 = z16;
                        i2 = 0;
                    } else {
                        j5 = 5570560;
                        popupPosition2 = null;
                    }
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & 24640) == 0) {
                        i6 = 0;
                    } else {
                        if (aVar6 != null) {
                            observableInt2 = aVar6.f49128m;
                        } else {
                            observableInt2 = null;
                        }
                        R(6, observableInt2);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 24704) == 0) {
                        z16 = false;
                    } else {
                        if (aVar6 != null) {
                            observableBoolean7 = aVar6.p;
                        } else {
                            observableBoolean7 = null;
                        }
                        R(7, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z16 = observableBoolean7.b;
                        } else {
                            z16 = false;
                        }
                    }
                    if ((j2 & 25088) == 0) {
                        z17 = false;
                    } else {
                        if (aVar6 != null) {
                            observableBoolean6 = aVar6.f49124i;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(9, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z17 = observableBoolean6.b;
                        } else {
                            z17 = false;
                        }
                    }
                    if ((j2 & 25600) != 0) {
                        if (aVar6 != null) {
                            observableField = aVar6.z;
                        } else {
                            observableField = null;
                        }
                        j11 = j2;
                        R(10, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & 26640) != 0) {
                            if (aVar6 != null) {
                                observableBoolean5 = aVar6.f49123h;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(11, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z20 = observableBoolean5.b;
                            } else {
                                z20 = false;
                            }
                            if ((j11 & 26624) != 0) {
                                if (z20) {
                                    j11 |= j5;
                                } else {
                                    j11 |= j4;
                                }
                            }
                            if ((j11 & 26624) != 0) {
                                aVar5 = aVar4;
                                frameLayout = this.A;
                                if (z20) {
                                    resources = frameLayout.getResources();
                                    i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                                }
                                dimension = resources.getDimension(i7);
                                linearLayoutCompat = this.D;
                                if (z20) {
                                    dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                } else {
                                    dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                }
                                linearLayoutCompat2 = this.D;
                                if (z20) {
                                    dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                                } else {
                                    dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                                }
                                frameLayout2 = this.A;
                                if (z20) {
                                    f8 = dimension4;
                                    dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                } else {
                                    f8 = dimension4;
                                    dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                }
                            } else {
                                aVar5 = aVar4;
                                observableBoolean5 = observableBoolean5;
                                dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            boolean z213 = !z20;
                            if ((j11 & 26640) != 0) {
                                if (z20) {
                                    j11 |= j3;
                                } else {
                                    j11 |= 33554432;
                                }
                            }
                            long j16 = j11;
                            f7 = dimension3;
                            z19 = z20;
                            z18 = z213;
                            j12 = j16;
                        } else {
                            aVar5 = aVar4;
                            j12 = j11;
                            z18 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            z19 = false;
                            observableBoolean5 = null;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j12 & 28672) != 0) {
                            j13 = j12;
                            if (aVar6 != null) {
                                observableInt = aVar6.n;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                boolean z214 = z15;
                                i3 = i5;
                                f2 = f7;
                                z5 = z214;
                                boolean z215 = z18;
                                observableBoolean = observableBoolean4;
                                f5 = f8;
                                z6 = z215;
                                aVar = aVar5;
                                boolean z216 = z16;
                                i2 = observableInt.b;
                                z = z17;
                                z3 = z13;
                                f4 = dimension2;
                                observableBoolean2 = observableBoolean5;
                                j6 = j13;
                                z7 = z19;
                                popupPosition = popupPosition2;
                                i4 = i6;
                                f3 = dimension;
                                z4 = z14;
                                aVar2 = aVar3;
                                z2 = z216;
                            }
                        } else {
                            j13 = j12;
                        }
                        boolean z217 = z15;
                        i3 = i5;
                        f2 = f7;
                        z5 = z217;
                        boolean z218 = z18;
                        observableBoolean = observableBoolean4;
                        f5 = f8;
                        z6 = z218;
                        z = z17;
                        aVar = aVar5;
                        z3 = z13;
                        f4 = dimension2;
                        observableBoolean2 = observableBoolean5;
                        j6 = j13;
                        z7 = z19;
                        popupPosition = popupPosition2;
                        i4 = i6;
                        f3 = dimension;
                        z4 = z14;
                        aVar2 = aVar3;
                        z2 = z16;
                        i2 = 0;
                    } else {
                        j11 = j2;
                    }
                    if ((j11 & 26640) != 0) {
                        if (aVar6 != null) {
                            observableBoolean5 = aVar6.f49123h;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(11, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z20 = observableBoolean5.b;
                        } else {
                            z20 = false;
                        }
                        if ((j11 & 26624) != 0) {
                            if (z20) {
                                j11 |= j5;
                            } else {
                                j11 |= j4;
                            }
                        }
                        if ((j11 & 26624) != 0) {
                            aVar5 = aVar4;
                            frameLayout = this.A;
                            if (z20) {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                            } else {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                            }
                            dimension = resources.getDimension(i7);
                            linearLayoutCompat = this.D;
                            if (z20) {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                            linearLayoutCompat2 = this.D;
                            if (z20) {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                            } else {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                            }
                            frameLayout2 = this.A;
                            if (z20) {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                        } else {
                            aVar5 = aVar4;
                            observableBoolean5 = observableBoolean5;
                            dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        boolean z219 = !z20;
                        if ((j11 & 26640) != 0) {
                            if (z20) {
                                j11 |= j3;
                            } else {
                                j11 |= 33554432;
                            }
                        }
                        long j17 = j11;
                        f7 = dimension3;
                        z19 = z20;
                        z18 = z219;
                        j12 = j17;
                    } else {
                        aVar5 = aVar4;
                        j12 = j11;
                        z18 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z19 = false;
                        observableBoolean5 = null;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 28672) != 0) {
                        j13 = j12;
                        if (aVar6 != null) {
                            observableInt = aVar6.n;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            boolean z2110 = z15;
                            i3 = i5;
                            f2 = f7;
                            z5 = z2110;
                            boolean z2111 = z18;
                            observableBoolean = observableBoolean4;
                            f5 = f8;
                            z6 = z2111;
                            aVar = aVar5;
                            boolean z2112 = z16;
                            i2 = observableInt.b;
                            z = z17;
                            z3 = z13;
                            f4 = dimension2;
                            observableBoolean2 = observableBoolean5;
                            j6 = j13;
                            z7 = z19;
                            popupPosition = popupPosition2;
                            i4 = i6;
                            f3 = dimension;
                            z4 = z14;
                            aVar2 = aVar3;
                            z2 = z2112;
                        }
                    } else {
                        j13 = j12;
                    }
                    boolean z2113 = z15;
                    i3 = i5;
                    f2 = f7;
                    z5 = z2113;
                    boolean z2114 = z18;
                    observableBoolean = observableBoolean4;
                    f5 = f8;
                    z6 = z2114;
                    z = z17;
                    aVar = aVar5;
                    z3 = z13;
                    f4 = dimension2;
                    observableBoolean2 = observableBoolean5;
                    j6 = j13;
                    z7 = z19;
                    popupPosition = popupPosition2;
                    i4 = i6;
                    f3 = dimension;
                    z4 = z14;
                    aVar2 = aVar3;
                    z2 = z16;
                    i2 = 0;
                } else {
                    observableBoolean4 = null;
                }
                if ((j2 & 24864) != 0) {
                    if (aVar6 != null) {
                        observableField2 = aVar6.u;
                        j5 = 5570560;
                        observableFloat = aVar6.v;
                    } else {
                        j5 = 5570560;
                        observableField2 = null;
                        observableFloat = null;
                    }
                    R(5, observableField2);
                    R(8, observableFloat);
                    if (observableField2 != null) {
                        popupPosition2 = (PopupPosition) observableField2.e();
                    } else {
                        popupPosition2 = null;
                    }
                    if (observableFloat != null) {
                        f6 = observableFloat.b;
                    }
                    if ((j2 & 24640) == 0) {
                        i6 = 0;
                    } else {
                        if (aVar6 != null) {
                            observableInt2 = aVar6.f49128m;
                        } else {
                            observableInt2 = null;
                        }
                        R(6, observableInt2);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 24704) == 0) {
                        z16 = false;
                    } else {
                        if (aVar6 != null) {
                            observableBoolean7 = aVar6.p;
                        } else {
                            observableBoolean7 = null;
                        }
                        R(7, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z16 = observableBoolean7.b;
                        } else {
                            z16 = false;
                        }
                    }
                    if ((j2 & 25088) == 0) {
                        z17 = false;
                    } else {
                        if (aVar6 != null) {
                            observableBoolean6 = aVar6.f49124i;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(9, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z17 = observableBoolean6.b;
                        } else {
                            z17 = false;
                        }
                    }
                    if ((j2 & 25600) != 0) {
                        if (aVar6 != null) {
                            observableField = aVar6.z;
                        } else {
                            observableField = null;
                        }
                        j11 = j2;
                        R(10, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & 26640) != 0) {
                            if (aVar6 != null) {
                                observableBoolean5 = aVar6.f49123h;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(11, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z20 = observableBoolean5.b;
                            } else {
                                z20 = false;
                            }
                            if ((j11 & 26624) != 0) {
                                if (z20) {
                                    j11 |= j5;
                                } else {
                                    j11 |= j4;
                                }
                            }
                            if ((j11 & 26624) != 0) {
                                aVar5 = aVar4;
                                frameLayout = this.A;
                                if (z20) {
                                    resources = frameLayout.getResources();
                                    i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                                }
                                dimension = resources.getDimension(i7);
                                linearLayoutCompat = this.D;
                                if (z20) {
                                    dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                } else {
                                    dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                }
                                linearLayoutCompat2 = this.D;
                                if (z20) {
                                    dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                                } else {
                                    dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                                }
                                frameLayout2 = this.A;
                                if (z20) {
                                    f8 = dimension4;
                                    dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                } else {
                                    f8 = dimension4;
                                    dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                }
                            } else {
                                aVar5 = aVar4;
                                observableBoolean5 = observableBoolean5;
                                dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            boolean z2115 = !z20;
                            if ((j11 & 26640) != 0) {
                                if (z20) {
                                    j11 |= j3;
                                } else {
                                    j11 |= 33554432;
                                }
                            }
                            long j18 = j11;
                            f7 = dimension3;
                            z19 = z20;
                            z18 = z2115;
                            j12 = j18;
                        } else {
                            aVar5 = aVar4;
                            j12 = j11;
                            z18 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            z19 = false;
                            observableBoolean5 = null;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j12 & 28672) != 0) {
                            j13 = j12;
                            if (aVar6 != null) {
                                observableInt = aVar6.n;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                boolean z2116 = z15;
                                i3 = i5;
                                f2 = f7;
                                z5 = z2116;
                                boolean z2117 = z18;
                                observableBoolean = observableBoolean4;
                                f5 = f8;
                                z6 = z2117;
                                aVar = aVar5;
                                boolean z2118 = z16;
                                i2 = observableInt.b;
                                z = z17;
                                z3 = z13;
                                f4 = dimension2;
                                observableBoolean2 = observableBoolean5;
                                j6 = j13;
                                z7 = z19;
                                popupPosition = popupPosition2;
                                i4 = i6;
                                f3 = dimension;
                                z4 = z14;
                                aVar2 = aVar3;
                                z2 = z2118;
                            }
                        } else {
                            j13 = j12;
                        }
                        boolean z2119 = z15;
                        i3 = i5;
                        f2 = f7;
                        z5 = z2119;
                        boolean z21110 = z18;
                        observableBoolean = observableBoolean4;
                        f5 = f8;
                        z6 = z21110;
                        z = z17;
                        aVar = aVar5;
                        z3 = z13;
                        f4 = dimension2;
                        observableBoolean2 = observableBoolean5;
                        j6 = j13;
                        z7 = z19;
                        popupPosition = popupPosition2;
                        i4 = i6;
                        f3 = dimension;
                        z4 = z14;
                        aVar2 = aVar3;
                        z2 = z16;
                        i2 = 0;
                    } else {
                        j11 = j2;
                    }
                    if ((j11 & 26640) != 0) {
                        if (aVar6 != null) {
                            observableBoolean5 = aVar6.f49123h;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(11, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z20 = observableBoolean5.b;
                        } else {
                            z20 = false;
                        }
                        if ((j11 & 26624) != 0) {
                            if (z20) {
                                j11 |= j5;
                            } else {
                                j11 |= j4;
                            }
                        }
                        if ((j11 & 26624) != 0) {
                            aVar5 = aVar4;
                            frameLayout = this.A;
                            if (z20) {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                            } else {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                            }
                            dimension = resources.getDimension(i7);
                            linearLayoutCompat = this.D;
                            if (z20) {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                            linearLayoutCompat2 = this.D;
                            if (z20) {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                            } else {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                            }
                            frameLayout2 = this.A;
                            if (z20) {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                        } else {
                            aVar5 = aVar4;
                            observableBoolean5 = observableBoolean5;
                            dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        boolean z21111 = !z20;
                        if ((j11 & 26640) != 0) {
                            if (z20) {
                                j11 |= j3;
                            } else {
                                j11 |= 33554432;
                            }
                        }
                        long j19 = j11;
                        f7 = dimension3;
                        z19 = z20;
                        z18 = z21111;
                        j12 = j19;
                    } else {
                        aVar5 = aVar4;
                        j12 = j11;
                        z18 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z19 = false;
                        observableBoolean5 = null;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 28672) != 0) {
                        j13 = j12;
                        if (aVar6 != null) {
                            observableInt = aVar6.n;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            boolean z21112 = z15;
                            i3 = i5;
                            f2 = f7;
                            z5 = z21112;
                            boolean z21113 = z18;
                            observableBoolean = observableBoolean4;
                            f5 = f8;
                            z6 = z21113;
                            aVar = aVar5;
                            boolean z21114 = z16;
                            i2 = observableInt.b;
                            z = z17;
                            z3 = z13;
                            f4 = dimension2;
                            observableBoolean2 = observableBoolean5;
                            j6 = j13;
                            z7 = z19;
                            popupPosition = popupPosition2;
                            i4 = i6;
                            f3 = dimension;
                            z4 = z14;
                            aVar2 = aVar3;
                            z2 = z21114;
                        }
                    } else {
                        j13 = j12;
                    }
                    boolean z21115 = z15;
                    i3 = i5;
                    f2 = f7;
                    z5 = z21115;
                    boolean z21116 = z18;
                    observableBoolean = observableBoolean4;
                    f5 = f8;
                    z6 = z21116;
                    z = z17;
                    aVar = aVar5;
                    z3 = z13;
                    f4 = dimension2;
                    observableBoolean2 = observableBoolean5;
                    j6 = j13;
                    z7 = z19;
                    popupPosition = popupPosition2;
                    i4 = i6;
                    f3 = dimension;
                    z4 = z14;
                    aVar2 = aVar3;
                    z2 = z16;
                    i2 = 0;
                } else {
                    j5 = 5570560;
                    popupPosition2 = null;
                }
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & 24640) == 0) {
                    i6 = 0;
                } else {
                    if (aVar6 != null) {
                        observableInt2 = aVar6.f49128m;
                    } else {
                        observableInt2 = null;
                    }
                    R(6, observableInt2);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 24704) == 0) {
                    z16 = false;
                } else {
                    if (aVar6 != null) {
                        observableBoolean7 = aVar6.p;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(7, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z16 = observableBoolean7.b;
                    } else {
                        z16 = false;
                    }
                }
                if ((j2 & 25088) == 0) {
                    z17 = false;
                } else {
                    if (aVar6 != null) {
                        observableBoolean6 = aVar6.f49124i;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(9, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z17 = observableBoolean6.b;
                    } else {
                        z17 = false;
                    }
                }
                if ((j2 & 25600) != 0) {
                    if (aVar6 != null) {
                        observableField = aVar6.z;
                    } else {
                        observableField = null;
                    }
                    j11 = j2;
                    R(10, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & 26640) != 0) {
                        if (aVar6 != null) {
                            observableBoolean5 = aVar6.f49123h;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(11, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z20 = observableBoolean5.b;
                        } else {
                            z20 = false;
                        }
                        if ((j11 & 26624) != 0) {
                            if (z20) {
                                j11 |= j5;
                            } else {
                                j11 |= j4;
                            }
                        }
                        if ((j11 & 26624) != 0) {
                            aVar5 = aVar4;
                            frameLayout = this.A;
                            if (z20) {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                            } else {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                            }
                            dimension = resources.getDimension(i7);
                            linearLayoutCompat = this.D;
                            if (z20) {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                            linearLayoutCompat2 = this.D;
                            if (z20) {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                            } else {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                            }
                            frameLayout2 = this.A;
                            if (z20) {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                        } else {
                            aVar5 = aVar4;
                            observableBoolean5 = observableBoolean5;
                            dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        boolean z21117 = !z20;
                        if ((j11 & 26640) != 0) {
                            if (z20) {
                                j11 |= j3;
                            } else {
                                j11 |= 33554432;
                            }
                        }
                        long j110 = j11;
                        f7 = dimension3;
                        z19 = z20;
                        z18 = z21117;
                        j12 = j110;
                    } else {
                        aVar5 = aVar4;
                        j12 = j11;
                        z18 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z19 = false;
                        observableBoolean5 = null;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 28672) != 0) {
                        j13 = j12;
                        if (aVar6 != null) {
                            observableInt = aVar6.n;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            boolean z21118 = z15;
                            i3 = i5;
                            f2 = f7;
                            z5 = z21118;
                            boolean z21119 = z18;
                            observableBoolean = observableBoolean4;
                            f5 = f8;
                            z6 = z21119;
                            aVar = aVar5;
                            boolean z211110 = z16;
                            i2 = observableInt.b;
                            z = z17;
                            z3 = z13;
                            f4 = dimension2;
                            observableBoolean2 = observableBoolean5;
                            j6 = j13;
                            z7 = z19;
                            popupPosition = popupPosition2;
                            i4 = i6;
                            f3 = dimension;
                            z4 = z14;
                            aVar2 = aVar3;
                            z2 = z211110;
                        }
                    } else {
                        j13 = j12;
                    }
                    boolean z211111 = z15;
                    i3 = i5;
                    f2 = f7;
                    z5 = z211111;
                    boolean z211112 = z18;
                    observableBoolean = observableBoolean4;
                    f5 = f8;
                    z6 = z211112;
                    z = z17;
                    aVar = aVar5;
                    z3 = z13;
                    f4 = dimension2;
                    observableBoolean2 = observableBoolean5;
                    j6 = j13;
                    z7 = z19;
                    popupPosition = popupPosition2;
                    i4 = i6;
                    f3 = dimension;
                    z4 = z14;
                    aVar2 = aVar3;
                    z2 = z16;
                    i2 = 0;
                } else {
                    j11 = j2;
                }
                if ((j11 & 26640) != 0) {
                    if (aVar6 != null) {
                        observableBoolean5 = aVar6.f49123h;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(11, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z20 = observableBoolean5.b;
                    } else {
                        z20 = false;
                    }
                    if ((j11 & 26624) != 0) {
                        if (z20) {
                            j11 |= j5;
                        } else {
                            j11 |= j4;
                        }
                    }
                    if ((j11 & 26624) != 0) {
                        aVar5 = aVar4;
                        frameLayout = this.A;
                        if (z20) {
                            resources = frameLayout.getResources();
                            i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                        } else {
                            resources = frameLayout.getResources();
                            i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                        }
                        dimension = resources.getDimension(i7);
                        linearLayoutCompat = this.D;
                        if (z20) {
                            dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                        } else {
                            dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                        }
                        linearLayoutCompat2 = this.D;
                        if (z20) {
                            dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                        } else {
                            dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                        }
                        frameLayout2 = this.A;
                        if (z20) {
                            f8 = dimension4;
                            dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                        } else {
                            f8 = dimension4;
                            dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                        }
                    } else {
                        aVar5 = aVar4;
                        observableBoolean5 = observableBoolean5;
                        dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    boolean z211113 = !z20;
                    if ((j11 & 26640) != 0) {
                        if (z20) {
                            j11 |= j3;
                        } else {
                            j11 |= 33554432;
                        }
                    }
                    long j111 = j11;
                    f7 = dimension3;
                    z19 = z20;
                    z18 = z211113;
                    j12 = j111;
                } else {
                    aVar5 = aVar4;
                    j12 = j11;
                    z18 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z19 = false;
                    observableBoolean5 = null;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j12 & 28672) != 0) {
                    j13 = j12;
                    if (aVar6 != null) {
                        observableInt = aVar6.n;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        boolean z211114 = z15;
                        i3 = i5;
                        f2 = f7;
                        z5 = z211114;
                        boolean z211115 = z18;
                        observableBoolean = observableBoolean4;
                        f5 = f8;
                        z6 = z211115;
                        aVar = aVar5;
                        boolean z211116 = z16;
                        i2 = observableInt.b;
                        z = z17;
                        z3 = z13;
                        f4 = dimension2;
                        observableBoolean2 = observableBoolean5;
                        j6 = j13;
                        z7 = z19;
                        popupPosition = popupPosition2;
                        i4 = i6;
                        f3 = dimension;
                        z4 = z14;
                        aVar2 = aVar3;
                        z2 = z211116;
                    }
                } else {
                    j13 = j12;
                }
                boolean z211117 = z15;
                i3 = i5;
                f2 = f7;
                z5 = z211117;
                boolean z211118 = z18;
                observableBoolean = observableBoolean4;
                f5 = f8;
                z6 = z211118;
                z = z17;
                aVar = aVar5;
                z3 = z13;
                f4 = dimension2;
                observableBoolean2 = observableBoolean5;
                j6 = j13;
                z7 = z19;
                popupPosition = popupPosition2;
                i4 = i6;
                f3 = dimension;
                z4 = z14;
                aVar2 = aVar3;
                z2 = z16;
                i2 = 0;
            } else {
                j3 = 67108864;
            }
            j10 = j2 & 26632;
            if (j10 != 0) {
                if (aVar6 != null) {
                    observableBoolean8 = aVar6.f49127l;
                } else {
                    observableBoolean8 = null;
                }
                j4 = 2785280;
                R(3, observableBoolean8);
                if (observableBoolean8 != null) {
                    z14 = observableBoolean8.b;
                } else {
                    z14 = false;
                }
                if (j10 != 0) {
                    if (z14) {
                        j2 |= 16777216;
                    } else {
                        j2 |= 8388608;
                    }
                }
            } else {
                j4 = 2785280;
                z14 = false;
            }
            if ((j2 & 24592) != 0) {
                if (aVar6 != null) {
                    observableBoolean4 = aVar6.f49126k;
                } else {
                    observableBoolean4 = null;
                }
                R(4, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                if ((j2 & 24864) != 0) {
                    if (aVar6 != null) {
                        observableField2 = aVar6.u;
                        j5 = 5570560;
                        observableFloat = aVar6.v;
                    } else {
                        j5 = 5570560;
                        observableField2 = null;
                        observableFloat = null;
                    }
                    R(5, observableField2);
                    R(8, observableFloat);
                    if (observableField2 != null) {
                        popupPosition2 = (PopupPosition) observableField2.e();
                    } else {
                        popupPosition2 = null;
                    }
                    if (observableFloat != null) {
                        f6 = observableFloat.b;
                    }
                    if ((j2 & 24640) == 0) {
                        i6 = 0;
                    } else {
                        if (aVar6 != null) {
                            observableInt2 = aVar6.f49128m;
                        } else {
                            observableInt2 = null;
                        }
                        R(6, observableInt2);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 24704) == 0) {
                        z16 = false;
                    } else {
                        if (aVar6 != null) {
                            observableBoolean7 = aVar6.p;
                        } else {
                            observableBoolean7 = null;
                        }
                        R(7, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z16 = observableBoolean7.b;
                        } else {
                            z16 = false;
                        }
                    }
                    if ((j2 & 25088) == 0) {
                        z17 = false;
                    } else {
                        if (aVar6 != null) {
                            observableBoolean6 = aVar6.f49124i;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(9, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z17 = observableBoolean6.b;
                        } else {
                            z17 = false;
                        }
                    }
                    if ((j2 & 25600) != 0) {
                        if (aVar6 != null) {
                            observableField = aVar6.z;
                        } else {
                            observableField = null;
                        }
                        j11 = j2;
                        R(10, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & 26640) != 0) {
                            if (aVar6 != null) {
                                observableBoolean5 = aVar6.f49123h;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(11, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z20 = observableBoolean5.b;
                            } else {
                                z20 = false;
                            }
                            if ((j11 & 26624) != 0) {
                                if (z20) {
                                    j11 |= j5;
                                } else {
                                    j11 |= j4;
                                }
                            }
                            if ((j11 & 26624) != 0) {
                                aVar5 = aVar4;
                                frameLayout = this.A;
                                if (z20) {
                                    resources = frameLayout.getResources();
                                    i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                                }
                                dimension = resources.getDimension(i7);
                                linearLayoutCompat = this.D;
                                if (z20) {
                                    dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                } else {
                                    dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                }
                                linearLayoutCompat2 = this.D;
                                if (z20) {
                                    dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                                } else {
                                    dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                                }
                                frameLayout2 = this.A;
                                if (z20) {
                                    f8 = dimension4;
                                    dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                                } else {
                                    f8 = dimension4;
                                    dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                                }
                            } else {
                                aVar5 = aVar4;
                                observableBoolean5 = observableBoolean5;
                                dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            boolean z211119 = !z20;
                            if ((j11 & 26640) != 0) {
                                if (z20) {
                                    j11 |= j3;
                                } else {
                                    j11 |= 33554432;
                                }
                            }
                            long j112 = j11;
                            f7 = dimension3;
                            z19 = z20;
                            z18 = z211119;
                            j12 = j112;
                        } else {
                            aVar5 = aVar4;
                            j12 = j11;
                            z18 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            z19 = false;
                            observableBoolean5 = null;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j12 & 28672) != 0) {
                            j13 = j12;
                            if (aVar6 != null) {
                                observableInt = aVar6.n;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                boolean z2111110 = z15;
                                i3 = i5;
                                f2 = f7;
                                z5 = z2111110;
                                boolean z2111111 = z18;
                                observableBoolean = observableBoolean4;
                                f5 = f8;
                                z6 = z2111111;
                                aVar = aVar5;
                                boolean z2111112 = z16;
                                i2 = observableInt.b;
                                z = z17;
                                z3 = z13;
                                f4 = dimension2;
                                observableBoolean2 = observableBoolean5;
                                j6 = j13;
                                z7 = z19;
                                popupPosition = popupPosition2;
                                i4 = i6;
                                f3 = dimension;
                                z4 = z14;
                                aVar2 = aVar3;
                                z2 = z2111112;
                            }
                        } else {
                            j13 = j12;
                        }
                        boolean z2111113 = z15;
                        i3 = i5;
                        f2 = f7;
                        z5 = z2111113;
                        boolean z2111114 = z18;
                        observableBoolean = observableBoolean4;
                        f5 = f8;
                        z6 = z2111114;
                        z = z17;
                        aVar = aVar5;
                        z3 = z13;
                        f4 = dimension2;
                        observableBoolean2 = observableBoolean5;
                        j6 = j13;
                        z7 = z19;
                        popupPosition = popupPosition2;
                        i4 = i6;
                        f3 = dimension;
                        z4 = z14;
                        aVar2 = aVar3;
                        z2 = z16;
                        i2 = 0;
                    } else {
                        j11 = j2;
                    }
                    if ((j11 & 26640) != 0) {
                        if (aVar6 != null) {
                            observableBoolean5 = aVar6.f49123h;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(11, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z20 = observableBoolean5.b;
                        } else {
                            z20 = false;
                        }
                        if ((j11 & 26624) != 0) {
                            if (z20) {
                                j11 |= j5;
                            } else {
                                j11 |= j4;
                            }
                        }
                        if ((j11 & 26624) != 0) {
                            aVar5 = aVar4;
                            frameLayout = this.A;
                            if (z20) {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                            } else {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                            }
                            dimension = resources.getDimension(i7);
                            linearLayoutCompat = this.D;
                            if (z20) {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                            linearLayoutCompat2 = this.D;
                            if (z20) {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                            } else {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                            }
                            frameLayout2 = this.A;
                            if (z20) {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                        } else {
                            aVar5 = aVar4;
                            observableBoolean5 = observableBoolean5;
                            dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        boolean z2111115 = !z20;
                        if ((j11 & 26640) != 0) {
                            if (z20) {
                                j11 |= j3;
                            } else {
                                j11 |= 33554432;
                            }
                        }
                        long j113 = j11;
                        f7 = dimension3;
                        z19 = z20;
                        z18 = z2111115;
                        j12 = j113;
                    } else {
                        aVar5 = aVar4;
                        j12 = j11;
                        z18 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z19 = false;
                        observableBoolean5 = null;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 28672) != 0) {
                        j13 = j12;
                        if (aVar6 != null) {
                            observableInt = aVar6.n;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            boolean z2111116 = z15;
                            i3 = i5;
                            f2 = f7;
                            z5 = z2111116;
                            boolean z2111117 = z18;
                            observableBoolean = observableBoolean4;
                            f5 = f8;
                            z6 = z2111117;
                            aVar = aVar5;
                            boolean z2111118 = z16;
                            i2 = observableInt.b;
                            z = z17;
                            z3 = z13;
                            f4 = dimension2;
                            observableBoolean2 = observableBoolean5;
                            j6 = j13;
                            z7 = z19;
                            popupPosition = popupPosition2;
                            i4 = i6;
                            f3 = dimension;
                            z4 = z14;
                            aVar2 = aVar3;
                            z2 = z2111118;
                        }
                    } else {
                        j13 = j12;
                    }
                    boolean z2111119 = z15;
                    i3 = i5;
                    f2 = f7;
                    z5 = z2111119;
                    boolean z21111110 = z18;
                    observableBoolean = observableBoolean4;
                    f5 = f8;
                    z6 = z21111110;
                    z = z17;
                    aVar = aVar5;
                    z3 = z13;
                    f4 = dimension2;
                    observableBoolean2 = observableBoolean5;
                    j6 = j13;
                    z7 = z19;
                    popupPosition = popupPosition2;
                    i4 = i6;
                    f3 = dimension;
                    z4 = z14;
                    aVar2 = aVar3;
                    z2 = z16;
                    i2 = 0;
                } else {
                    j5 = 5570560;
                    popupPosition2 = null;
                }
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & 24640) == 0) {
                    i6 = 0;
                } else {
                    if (aVar6 != null) {
                        observableInt2 = aVar6.f49128m;
                    } else {
                        observableInt2 = null;
                    }
                    R(6, observableInt2);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 24704) == 0) {
                    z16 = false;
                } else {
                    if (aVar6 != null) {
                        observableBoolean7 = aVar6.p;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(7, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z16 = observableBoolean7.b;
                    } else {
                        z16 = false;
                    }
                }
                if ((j2 & 25088) == 0) {
                    z17 = false;
                } else {
                    if (aVar6 != null) {
                        observableBoolean6 = aVar6.f49124i;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(9, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z17 = observableBoolean6.b;
                    } else {
                        z17 = false;
                    }
                }
                if ((j2 & 25600) != 0) {
                    if (aVar6 != null) {
                        observableField = aVar6.z;
                    } else {
                        observableField = null;
                    }
                    j11 = j2;
                    R(10, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & 26640) != 0) {
                        if (aVar6 != null) {
                            observableBoolean5 = aVar6.f49123h;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(11, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z20 = observableBoolean5.b;
                        } else {
                            z20 = false;
                        }
                        if ((j11 & 26624) != 0) {
                            if (z20) {
                                j11 |= j5;
                            } else {
                                j11 |= j4;
                            }
                        }
                        if ((j11 & 26624) != 0) {
                            aVar5 = aVar4;
                            frameLayout = this.A;
                            if (z20) {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                            } else {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                            }
                            dimension = resources.getDimension(i7);
                            linearLayoutCompat = this.D;
                            if (z20) {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                            linearLayoutCompat2 = this.D;
                            if (z20) {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                            } else {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                            }
                            frameLayout2 = this.A;
                            if (z20) {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                        } else {
                            aVar5 = aVar4;
                            observableBoolean5 = observableBoolean5;
                            dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        boolean z21111111 = !z20;
                        if ((j11 & 26640) != 0) {
                            if (z20) {
                                j11 |= j3;
                            } else {
                                j11 |= 33554432;
                            }
                        }
                        long j114 = j11;
                        f7 = dimension3;
                        z19 = z20;
                        z18 = z21111111;
                        j12 = j114;
                    } else {
                        aVar5 = aVar4;
                        j12 = j11;
                        z18 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z19 = false;
                        observableBoolean5 = null;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 28672) != 0) {
                        j13 = j12;
                        if (aVar6 != null) {
                            observableInt = aVar6.n;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            boolean z21111112 = z15;
                            i3 = i5;
                            f2 = f7;
                            z5 = z21111112;
                            boolean z21111113 = z18;
                            observableBoolean = observableBoolean4;
                            f5 = f8;
                            z6 = z21111113;
                            aVar = aVar5;
                            boolean z21111114 = z16;
                            i2 = observableInt.b;
                            z = z17;
                            z3 = z13;
                            f4 = dimension2;
                            observableBoolean2 = observableBoolean5;
                            j6 = j13;
                            z7 = z19;
                            popupPosition = popupPosition2;
                            i4 = i6;
                            f3 = dimension;
                            z4 = z14;
                            aVar2 = aVar3;
                            z2 = z21111114;
                        }
                    } else {
                        j13 = j12;
                    }
                    boolean z21111115 = z15;
                    i3 = i5;
                    f2 = f7;
                    z5 = z21111115;
                    boolean z21111116 = z18;
                    observableBoolean = observableBoolean4;
                    f5 = f8;
                    z6 = z21111116;
                    z = z17;
                    aVar = aVar5;
                    z3 = z13;
                    f4 = dimension2;
                    observableBoolean2 = observableBoolean5;
                    j6 = j13;
                    z7 = z19;
                    popupPosition = popupPosition2;
                    i4 = i6;
                    f3 = dimension;
                    z4 = z14;
                    aVar2 = aVar3;
                    z2 = z16;
                    i2 = 0;
                } else {
                    j11 = j2;
                }
                if ((j11 & 26640) != 0) {
                    if (aVar6 != null) {
                        observableBoolean5 = aVar6.f49123h;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(11, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z20 = observableBoolean5.b;
                    } else {
                        z20 = false;
                    }
                    if ((j11 & 26624) != 0) {
                        if (z20) {
                            j11 |= j5;
                        } else {
                            j11 |= j4;
                        }
                    }
                    if ((j11 & 26624) != 0) {
                        aVar5 = aVar4;
                        frameLayout = this.A;
                        if (z20) {
                            resources = frameLayout.getResources();
                            i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                        } else {
                            resources = frameLayout.getResources();
                            i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                        }
                        dimension = resources.getDimension(i7);
                        linearLayoutCompat = this.D;
                        if (z20) {
                            dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                        } else {
                            dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                        }
                        linearLayoutCompat2 = this.D;
                        if (z20) {
                            dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                        } else {
                            dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                        }
                        frameLayout2 = this.A;
                        if (z20) {
                            f8 = dimension4;
                            dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                        } else {
                            f8 = dimension4;
                            dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                        }
                    } else {
                        aVar5 = aVar4;
                        observableBoolean5 = observableBoolean5;
                        dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    boolean z21111117 = !z20;
                    if ((j11 & 26640) != 0) {
                        if (z20) {
                            j11 |= j3;
                        } else {
                            j11 |= 33554432;
                        }
                    }
                    long j115 = j11;
                    f7 = dimension3;
                    z19 = z20;
                    z18 = z21111117;
                    j12 = j115;
                } else {
                    aVar5 = aVar4;
                    j12 = j11;
                    z18 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z19 = false;
                    observableBoolean5 = null;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j12 & 28672) != 0) {
                    j13 = j12;
                    if (aVar6 != null) {
                        observableInt = aVar6.n;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        boolean z21111118 = z15;
                        i3 = i5;
                        f2 = f7;
                        z5 = z21111118;
                        boolean z21111119 = z18;
                        observableBoolean = observableBoolean4;
                        f5 = f8;
                        z6 = z21111119;
                        aVar = aVar5;
                        boolean z211111110 = z16;
                        i2 = observableInt.b;
                        z = z17;
                        z3 = z13;
                        f4 = dimension2;
                        observableBoolean2 = observableBoolean5;
                        j6 = j13;
                        z7 = z19;
                        popupPosition = popupPosition2;
                        i4 = i6;
                        f3 = dimension;
                        z4 = z14;
                        aVar2 = aVar3;
                        z2 = z211111110;
                    }
                } else {
                    j13 = j12;
                }
                boolean z211111111 = z15;
                i3 = i5;
                f2 = f7;
                z5 = z211111111;
                boolean z211111112 = z18;
                observableBoolean = observableBoolean4;
                f5 = f8;
                z6 = z211111112;
                z = z17;
                aVar = aVar5;
                z3 = z13;
                f4 = dimension2;
                observableBoolean2 = observableBoolean5;
                j6 = j13;
                z7 = z19;
                popupPosition = popupPosition2;
                i4 = i6;
                f3 = dimension;
                z4 = z14;
                aVar2 = aVar3;
                z2 = z16;
                i2 = 0;
            } else {
                observableBoolean4 = null;
            }
            if ((j2 & 24864) != 0) {
                if (aVar6 != null) {
                    observableField2 = aVar6.u;
                    j5 = 5570560;
                    observableFloat = aVar6.v;
                } else {
                    j5 = 5570560;
                    observableField2 = null;
                    observableFloat = null;
                }
                R(5, observableField2);
                R(8, observableFloat);
                if (observableField2 != null) {
                    popupPosition2 = (PopupPosition) observableField2.e();
                } else {
                    popupPosition2 = null;
                }
                if (observableFloat != null) {
                    f6 = observableFloat.b;
                }
                if ((j2 & 24640) == 0) {
                    i6 = 0;
                } else {
                    if (aVar6 != null) {
                        observableInt2 = aVar6.f49128m;
                    } else {
                        observableInt2 = null;
                    }
                    R(6, observableInt2);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 24704) == 0) {
                    z16 = false;
                } else {
                    if (aVar6 != null) {
                        observableBoolean7 = aVar6.p;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(7, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z16 = observableBoolean7.b;
                    } else {
                        z16 = false;
                    }
                }
                if ((j2 & 25088) == 0) {
                    z17 = false;
                } else {
                    if (aVar6 != null) {
                        observableBoolean6 = aVar6.f49124i;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(9, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z17 = observableBoolean6.b;
                    } else {
                        z17 = false;
                    }
                }
                if ((j2 & 25600) != 0) {
                    if (aVar6 != null) {
                        observableField = aVar6.z;
                    } else {
                        observableField = null;
                    }
                    j11 = j2;
                    R(10, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & 26640) != 0) {
                        if (aVar6 != null) {
                            observableBoolean5 = aVar6.f49123h;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(11, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z20 = observableBoolean5.b;
                        } else {
                            z20 = false;
                        }
                        if ((j11 & 26624) != 0) {
                            if (z20) {
                                j11 |= j5;
                            } else {
                                j11 |= j4;
                            }
                        }
                        if ((j11 & 26624) != 0) {
                            aVar5 = aVar4;
                            frameLayout = this.A;
                            if (z20) {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                            } else {
                                resources = frameLayout.getResources();
                                i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                            }
                            dimension = resources.getDimension(i7);
                            linearLayoutCompat = this.D;
                            if (z20) {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                            linearLayoutCompat2 = this.D;
                            if (z20) {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                            } else {
                                dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                            }
                            frameLayout2 = this.A;
                            if (z20) {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                            } else {
                                f8 = dimension4;
                                dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                            }
                        } else {
                            aVar5 = aVar4;
                            observableBoolean5 = observableBoolean5;
                            dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        boolean z211111113 = !z20;
                        if ((j11 & 26640) != 0) {
                            if (z20) {
                                j11 |= j3;
                            } else {
                                j11 |= 33554432;
                            }
                        }
                        long j116 = j11;
                        f7 = dimension3;
                        z19 = z20;
                        z18 = z211111113;
                        j12 = j116;
                    } else {
                        aVar5 = aVar4;
                        j12 = j11;
                        z18 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z19 = false;
                        observableBoolean5 = null;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 28672) != 0) {
                        j13 = j12;
                        if (aVar6 != null) {
                            observableInt = aVar6.n;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            boolean z211111114 = z15;
                            i3 = i5;
                            f2 = f7;
                            z5 = z211111114;
                            boolean z211111115 = z18;
                            observableBoolean = observableBoolean4;
                            f5 = f8;
                            z6 = z211111115;
                            aVar = aVar5;
                            boolean z211111116 = z16;
                            i2 = observableInt.b;
                            z = z17;
                            z3 = z13;
                            f4 = dimension2;
                            observableBoolean2 = observableBoolean5;
                            j6 = j13;
                            z7 = z19;
                            popupPosition = popupPosition2;
                            i4 = i6;
                            f3 = dimension;
                            z4 = z14;
                            aVar2 = aVar3;
                            z2 = z211111116;
                        }
                    } else {
                        j13 = j12;
                    }
                    boolean z211111117 = z15;
                    i3 = i5;
                    f2 = f7;
                    z5 = z211111117;
                    boolean z211111118 = z18;
                    observableBoolean = observableBoolean4;
                    f5 = f8;
                    z6 = z211111118;
                    z = z17;
                    aVar = aVar5;
                    z3 = z13;
                    f4 = dimension2;
                    observableBoolean2 = observableBoolean5;
                    j6 = j13;
                    z7 = z19;
                    popupPosition = popupPosition2;
                    i4 = i6;
                    f3 = dimension;
                    z4 = z14;
                    aVar2 = aVar3;
                    z2 = z16;
                    i2 = 0;
                } else {
                    j11 = j2;
                }
                if ((j11 & 26640) != 0) {
                    if (aVar6 != null) {
                        observableBoolean5 = aVar6.f49123h;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(11, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z20 = observableBoolean5.b;
                    } else {
                        z20 = false;
                    }
                    if ((j11 & 26624) != 0) {
                        if (z20) {
                            j11 |= j5;
                        } else {
                            j11 |= j4;
                        }
                    }
                    if ((j11 & 26624) != 0) {
                        aVar5 = aVar4;
                        frameLayout = this.A;
                        if (z20) {
                            resources = frameLayout.getResources();
                            i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                        } else {
                            resources = frameLayout.getResources();
                            i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                        }
                        dimension = resources.getDimension(i7);
                        linearLayoutCompat = this.D;
                        if (z20) {
                            dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                        } else {
                            dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                        }
                        linearLayoutCompat2 = this.D;
                        if (z20) {
                            dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                        } else {
                            dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                        }
                        frameLayout2 = this.A;
                        if (z20) {
                            f8 = dimension4;
                            dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                        } else {
                            f8 = dimension4;
                            dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                        }
                    } else {
                        aVar5 = aVar4;
                        observableBoolean5 = observableBoolean5;
                        dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    boolean z211111119 = !z20;
                    if ((j11 & 26640) != 0) {
                        if (z20) {
                            j11 |= j3;
                        } else {
                            j11 |= 33554432;
                        }
                    }
                    long j117 = j11;
                    f7 = dimension3;
                    z19 = z20;
                    z18 = z211111119;
                    j12 = j117;
                } else {
                    aVar5 = aVar4;
                    j12 = j11;
                    z18 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z19 = false;
                    observableBoolean5 = null;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j12 & 28672) != 0) {
                    j13 = j12;
                    if (aVar6 != null) {
                        observableInt = aVar6.n;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        boolean z2111111110 = z15;
                        i3 = i5;
                        f2 = f7;
                        z5 = z2111111110;
                        boolean z2111111111 = z18;
                        observableBoolean = observableBoolean4;
                        f5 = f8;
                        z6 = z2111111111;
                        aVar = aVar5;
                        boolean z2111111112 = z16;
                        i2 = observableInt.b;
                        z = z17;
                        z3 = z13;
                        f4 = dimension2;
                        observableBoolean2 = observableBoolean5;
                        j6 = j13;
                        z7 = z19;
                        popupPosition = popupPosition2;
                        i4 = i6;
                        f3 = dimension;
                        z4 = z14;
                        aVar2 = aVar3;
                        z2 = z2111111112;
                    }
                } else {
                    j13 = j12;
                }
                boolean z2111111113 = z15;
                i3 = i5;
                f2 = f7;
                z5 = z2111111113;
                boolean z2111111114 = z18;
                observableBoolean = observableBoolean4;
                f5 = f8;
                z6 = z2111111114;
                z = z17;
                aVar = aVar5;
                z3 = z13;
                f4 = dimension2;
                observableBoolean2 = observableBoolean5;
                j6 = j13;
                z7 = z19;
                popupPosition = popupPosition2;
                i4 = i6;
                f3 = dimension;
                z4 = z14;
                aVar2 = aVar3;
                z2 = z16;
                i2 = 0;
            } else {
                j5 = 5570560;
                popupPosition2 = null;
            }
            f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if ((j2 & 24640) == 0) {
                i6 = 0;
            } else {
                if (aVar6 != null) {
                    observableInt2 = aVar6.f49128m;
                } else {
                    observableInt2 = null;
                }
                R(6, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 24704) == 0) {
                z16 = false;
            } else {
                if (aVar6 != null) {
                    observableBoolean7 = aVar6.p;
                } else {
                    observableBoolean7 = null;
                }
                R(7, observableBoolean7);
                if (observableBoolean7 != null) {
                    z16 = observableBoolean7.b;
                } else {
                    z16 = false;
                }
            }
            if ((j2 & 25088) == 0) {
                z17 = false;
            } else {
                if (aVar6 != null) {
                    observableBoolean6 = aVar6.f49124i;
                } else {
                    observableBoolean6 = null;
                }
                R(9, observableBoolean6);
                if (observableBoolean6 != null) {
                    z17 = observableBoolean6.b;
                } else {
                    z17 = false;
                }
            }
            if ((j2 & 25600) != 0) {
                if (aVar6 != null) {
                    observableField = aVar6.z;
                } else {
                    observableField = null;
                }
                j11 = j2;
                R(10, observableField);
                if (observableField != null) {
                }
                if ((j11 & 26640) != 0) {
                    if (aVar6 != null) {
                        observableBoolean5 = aVar6.f49123h;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(11, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z20 = observableBoolean5.b;
                    } else {
                        z20 = false;
                    }
                    if ((j11 & 26624) != 0) {
                        if (z20) {
                            j11 |= j5;
                        } else {
                            j11 |= j4;
                        }
                    }
                    if ((j11 & 26624) != 0) {
                        aVar5 = aVar4;
                        frameLayout = this.A;
                        if (z20) {
                            resources = frameLayout.getResources();
                            i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                        } else {
                            resources = frameLayout.getResources();
                            i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                        }
                        dimension = resources.getDimension(i7);
                        linearLayoutCompat = this.D;
                        if (z20) {
                            dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                        } else {
                            dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                        }
                        linearLayoutCompat2 = this.D;
                        if (z20) {
                            dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                        } else {
                            dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                        }
                        frameLayout2 = this.A;
                        if (z20) {
                            f8 = dimension4;
                            dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                        } else {
                            f8 = dimension4;
                            dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                        }
                    } else {
                        aVar5 = aVar4;
                        observableBoolean5 = observableBoolean5;
                        dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    boolean z2111111115 = !z20;
                    if ((j11 & 26640) != 0) {
                        if (z20) {
                            j11 |= j3;
                        } else {
                            j11 |= 33554432;
                        }
                    }
                    long j118 = j11;
                    f7 = dimension3;
                    z19 = z20;
                    z18 = z2111111115;
                    j12 = j118;
                } else {
                    aVar5 = aVar4;
                    j12 = j11;
                    z18 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z19 = false;
                    observableBoolean5 = null;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j12 & 28672) != 0) {
                    j13 = j12;
                    if (aVar6 != null) {
                        observableInt = aVar6.n;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        boolean z2111111116 = z15;
                        i3 = i5;
                        f2 = f7;
                        z5 = z2111111116;
                        boolean z2111111117 = z18;
                        observableBoolean = observableBoolean4;
                        f5 = f8;
                        z6 = z2111111117;
                        aVar = aVar5;
                        boolean z2111111118 = z16;
                        i2 = observableInt.b;
                        z = z17;
                        z3 = z13;
                        f4 = dimension2;
                        observableBoolean2 = observableBoolean5;
                        j6 = j13;
                        z7 = z19;
                        popupPosition = popupPosition2;
                        i4 = i6;
                        f3 = dimension;
                        z4 = z14;
                        aVar2 = aVar3;
                        z2 = z2111111118;
                    }
                } else {
                    j13 = j12;
                }
                boolean z2111111119 = z15;
                i3 = i5;
                f2 = f7;
                z5 = z2111111119;
                boolean z21111111110 = z18;
                observableBoolean = observableBoolean4;
                f5 = f8;
                z6 = z21111111110;
                z = z17;
                aVar = aVar5;
                z3 = z13;
                f4 = dimension2;
                observableBoolean2 = observableBoolean5;
                j6 = j13;
                z7 = z19;
                popupPosition = popupPosition2;
                i4 = i6;
                f3 = dimension;
                z4 = z14;
                aVar2 = aVar3;
                z2 = z16;
                i2 = 0;
            } else {
                j11 = j2;
            }
            if ((j11 & 26640) != 0) {
                if (aVar6 != null) {
                    observableBoolean5 = aVar6.f49123h;
                } else {
                    observableBoolean5 = null;
                }
                R(11, observableBoolean5);
                if (observableBoolean5 != null) {
                    z20 = observableBoolean5.b;
                } else {
                    z20 = false;
                }
                if ((j11 & 26624) != 0) {
                    if (z20) {
                        j11 |= j5;
                    } else {
                        j11 |= j4;
                    }
                }
                if ((j11 & 26624) != 0) {
                    aVar5 = aVar4;
                    frameLayout = this.A;
                    if (z20) {
                        resources = frameLayout.getResources();
                        i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_40dp;
                    } else {
                        resources = frameLayout.getResources();
                        i7 = in.swiggy.android.commonapp.f.dls_ck_dimen_8dp;
                    }
                    dimension = resources.getDimension(i7);
                    linearLayoutCompat = this.D;
                    if (z20) {
                        dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                    } else {
                        dimension2 = linearLayoutCompat.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                    }
                    linearLayoutCompat2 = this.D;
                    if (z20) {
                        dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_10dp);
                    } else {
                        dimension4 = linearLayoutCompat2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                    }
                    frameLayout2 = this.A;
                    if (z20) {
                        f8 = dimension4;
                        dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp);
                    } else {
                        f8 = dimension4;
                        dimension3 = frameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp);
                    }
                } else {
                    aVar5 = aVar4;
                    observableBoolean5 = observableBoolean5;
                    dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                boolean z21111111111 = !z20;
                if ((j11 & 26640) != 0) {
                    if (z20) {
                        j11 |= j3;
                    } else {
                        j11 |= 33554432;
                    }
                }
                long j119 = j11;
                f7 = dimension3;
                z19 = z20;
                z18 = z21111111111;
                j12 = j119;
            } else {
                aVar5 = aVar4;
                j12 = j11;
                z18 = false;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z19 = false;
                observableBoolean5 = null;
                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j12 & 28672) != 0) {
                j13 = j12;
                if (aVar6 != null) {
                    observableInt = aVar6.n;
                } else {
                    observableInt = null;
                }
                R(12, observableInt);
                if (observableInt != null) {
                    boolean z21111111112 = z15;
                    i3 = i5;
                    f2 = f7;
                    z5 = z21111111112;
                    boolean z21111111113 = z18;
                    observableBoolean = observableBoolean4;
                    f5 = f8;
                    z6 = z21111111113;
                    aVar = aVar5;
                    boolean z21111111114 = z16;
                    i2 = observableInt.b;
                    z = z17;
                    z3 = z13;
                    f4 = dimension2;
                    observableBoolean2 = observableBoolean5;
                    j6 = j13;
                    z7 = z19;
                    popupPosition = popupPosition2;
                    i4 = i6;
                    f3 = dimension;
                    z4 = z14;
                    aVar2 = aVar3;
                    z2 = z21111111114;
                }
            } else {
                j13 = j12;
            }
            boolean z21111111115 = z15;
            i3 = i5;
            f2 = f7;
            z5 = z21111111115;
            boolean z21111111116 = z18;
            observableBoolean = observableBoolean4;
            f5 = f8;
            z6 = z21111111116;
            z = z17;
            aVar = aVar5;
            z3 = z13;
            f4 = dimension2;
            observableBoolean2 = observableBoolean5;
            j6 = j13;
            z7 = z19;
            popupPosition = popupPosition2;
            i4 = i6;
            f3 = dimension;
            z4 = z14;
            aVar2 = aVar3;
            z2 = z16;
            i2 = 0;
        } else {
            j3 = 67108864;
            j4 = 2785280;
            j5 = 5570560;
            j6 = j2;
            z = false;
            aVar = null;
            i2 = 0;
            z2 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar2 = null;
            i3 = 0;
            i4 = 0;
            f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z3 = false;
            observableBoolean = null;
            z4 = false;
            z5 = false;
            popupPosition = null;
            observableBoolean2 = null;
            z6 = false;
            z7 = false;
        }
        if ((j6 & j3) != 0) {
            if (aVar6 != null) {
                observableBoolean = aVar6.f49126k;
            }
            z8 = z2;
            R(4, observableBoolean);
            if (observableBoolean != null) {
                z9 = observableBoolean.b;
            }
            if ((j6 & 16777216) != 0) {
                if (aVar6 != null) {
                    observableBoolean3 = aVar6.f49123h;
                } else {
                    observableBoolean3 = observableBoolean2;
                }
                R(11, observableBoolean3);
                if (observableBoolean3 != null) {
                    z7 = observableBoolean3.b;
                }
                if ((j6 & 26624) != 0) {
                    if (z7) {
                        j9 = j6 | j5;
                    } else {
                        j9 = j6 | j4;
                    }
                    j6 = j9;
                }
            }
            j7 = j6 & 26632;
            if (j7 != 0) {
                if (!z4) {
                    z7 = false;
                }
                z10 = z7;
            } else {
                z10 = false;
            }
            j8 = j6 & 26640;
            if (j8 != 0) {
                if (z6) {
                    z12 = z9;
                } else {
                    z12 = false;
                }
                z11 = z12;
            } else {
                z11 = false;
            }
            if ((j6 & 25088) != 0) {
                com.facebook.appevents.c.z0(this.x, z);
                com.facebook.appevents.c.z0(this.y, z);
            }
            if ((j6 & 25600) != 0) {
                in.swiggy.android.widget.clustercard.di.a.E(this.y, aVar, null);
            }
            if ((j6 & 28672) != 0) {
                kotlin.jvm.internal.m.k0(i2, this.A);
                kotlin.jvm.internal.m.k0(i2, this.I);
            }
            if ((j6 & 24640) != 0) {
                kotlin.jvm.internal.m.c0(i4, this.A);
                kotlin.jvm.internal.m.c0(i4, this.D);
                kotlin.jvm.internal.m.c0(i4, this.I);
            }
            if ((j6 & 26624) != 0) {
                kotlin.jvm.internal.m.i0(this.A, f2);
                kotlin.jvm.internal.m.j0(this.A, f3);
                kotlin.jvm.internal.m.f0(this.D, f4);
                in.swiggy.android.network.interceptors.v.E(this.D, f5);
                in.swiggy.android.network.interceptors.v.B(this.D, f5);
            }
            if ((j6 & 24592) != 0) {
                com.facebook.appevents.c.z0(this.A, z9);
                com.facebook.appevents.c.z0(this.D, z9);
            }
            if ((j6 & 24577) != 0) {
                FrameLayout frameLayout3 = this.A;
                float f9 = i3;
                in.swiggy.android.instamart_widgets.di.a.M(frameLayout3, f9, f9, f9, f9, androidx.databinding.z.n(frameLayout3, in.swiggy.android.commonapp.e.text_color_60));
                LinearLayoutCompat linearLayoutCompat3 = this.D;
                in.swiggy.android.instamart_widgets.di.a.M(linearLayoutCompat3, f9, f9, f9, f9, androidx.databinding.z.n(linearLayoutCompat3, in.swiggy.android.commonapp.e.text_color_60));
                FrameLayout frameLayout4 = this.I;
                in.swiggy.android.instamart_widgets.di.a.M(frameLayout4, f9, f9, f9, f9, androidx.databinding.z.n(frameLayout4, in.swiggy.android.commonapp.e.text_color_60));
            }
            if (j7 != 0) {
                com.facebook.appevents.c.z0(this.C, z10);
            }
            if ((j6 & 24580) != 0) {
                com.facebook.appevents.c.z0(this.F, z3);
            }
            if ((j6 & 24578) != 0) {
                in.swiggy.android.widget.clustercard.di.a.E(this.F, aVar2, null);
            }
            if ((j6 & 24864) != 0) {
                final ConstraintLayout constraintLayout = this.G;
                constraintLayout.getClass();
                popupPosition.getClass();
                Object parent = constraintLayout.getParent();
                parent.getClass();
                final View view = (View) parent;
                final PopupPosition popupPosition3 = popupPosition;
                constraintLayout.post(new Runnable() { // from class: in.swiggy.android.feature.homevideopopup.ui.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        i1.a(popupPosition3, constraintLayout, view, f6);
                    }
                });
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.I, z11);
            }
            if ((j6 & 24704) != 0) {
                com.facebook.appevents.c.z0(this.J, z8);
            }
            if ((j6 & 16384) != 0) {
                FrameLayout frameLayout5 = this.J;
                in.swiggy.android.instamart_widgets.di.a.M(frameLayout5, frameLayout5.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_x_large), this.J.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_x_large), this.J.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_x_large), this.J.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_x_large), androidx.databinding.z.n(this.J, in.swiggy.android.commonapp.e.text_color_60));
            }
        }
        z8 = z2;
        z9 = z5;
        if ((j6 & 16777216) != 0) {
            if (aVar6 != null) {
                observableBoolean3 = aVar6.f49123h;
            } else {
                observableBoolean3 = observableBoolean2;
            }
            R(11, observableBoolean3);
            if (observableBoolean3 != null) {
                z7 = observableBoolean3.b;
            }
            if ((j6 & 26624) != 0) {
                if (z7) {
                    j9 = j6 | j5;
                } else {
                    j9 = j6 | j4;
                }
                j6 = j9;
            }
        }
        j7 = j6 & 26632;
        if (j7 != 0) {
            if (!z4) {
                z7 = false;
            }
            z10 = z7;
        } else {
            z10 = false;
        }
        j8 = j6 & 26640;
        if (j8 != 0) {
            if (z6) {
                z12 = z9;
            } else {
                z12 = false;
            }
            z11 = z12;
        } else {
            z11 = false;
        }
        if ((j6 & 25088) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
            com.facebook.appevents.c.z0(this.y, z);
        }
        if ((j6 & 25600) != 0) {
            in.swiggy.android.widget.clustercard.di.a.E(this.y, aVar, null);
        }
        if ((j6 & 28672) != 0) {
            kotlin.jvm.internal.m.k0(i2, this.A);
            kotlin.jvm.internal.m.k0(i2, this.I);
        }
        if ((j6 & 24640) != 0) {
            kotlin.jvm.internal.m.c0(i4, this.A);
            kotlin.jvm.internal.m.c0(i4, this.D);
            kotlin.jvm.internal.m.c0(i4, this.I);
        }
        if ((j6 & 26624) != 0) {
            kotlin.jvm.internal.m.i0(this.A, f2);
            kotlin.jvm.internal.m.j0(this.A, f3);
            kotlin.jvm.internal.m.f0(this.D, f4);
            in.swiggy.android.network.interceptors.v.E(this.D, f5);
            in.swiggy.android.network.interceptors.v.B(this.D, f5);
        }
        if ((j6 & 24592) != 0) {
            com.facebook.appevents.c.z0(this.A, z9);
            com.facebook.appevents.c.z0(this.D, z9);
        }
        if ((j6 & 24577) != 0) {
            FrameLayout frameLayout6 = this.A;
            float f10 = i3;
            in.swiggy.android.instamart_widgets.di.a.M(frameLayout6, f10, f10, f10, f10, androidx.databinding.z.n(frameLayout6, in.swiggy.android.commonapp.e.text_color_60));
            LinearLayoutCompat linearLayoutCompat4 = this.D;
            in.swiggy.android.instamart_widgets.di.a.M(linearLayoutCompat4, f10, f10, f10, f10, androidx.databinding.z.n(linearLayoutCompat4, in.swiggy.android.commonapp.e.text_color_60));
            FrameLayout frameLayout7 = this.I;
            in.swiggy.android.instamart_widgets.di.a.M(frameLayout7, f10, f10, f10, f10, androidx.databinding.z.n(frameLayout7, in.swiggy.android.commonapp.e.text_color_60));
        }
        if (j7 != 0) {
            com.facebook.appevents.c.z0(this.C, z10);
        }
        if ((j6 & 24580) != 0) {
            com.facebook.appevents.c.z0(this.F, z3);
        }
        if ((j6 & 24578) != 0) {
            in.swiggy.android.widget.clustercard.di.a.E(this.F, aVar2, null);
        }
        if ((j6 & 24864) != 0) {
            final View constraintLayout2 = this.G;
            constraintLayout2.getClass();
            popupPosition.getClass();
            Object parent2 = constraintLayout2.getParent();
            parent2.getClass();
            final View view2 = (View) parent2;
            final PopupPosition popupPosition4 = popupPosition;
            constraintLayout2.post(new Runnable() { // from class: in.swiggy.android.feature.homevideopopup.ui.k
                @Override // java.lang.Runnable
                public final void run() {
                    i1.a(popupPosition4, constraintLayout2, view2, f6);
                }
            });
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.I, z11);
        }
        if ((j6 & 24704) != 0) {
            com.facebook.appevents.c.z0(this.J, z8);
        }
        if ((j6 & 16384) != 0) {
            FrameLayout frameLayout8 = this.J;
            in.swiggy.android.instamart_widgets.di.a.M(frameLayout8, frameLayout8.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_x_large), this.J.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_x_large), this.J.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_x_large), this.J.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_x_large), androidx.databinding.z.n(this.J, in.swiggy.android.commonapp.e.text_color_60));
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.N = 16384L;
        }
        C();
    }
}
