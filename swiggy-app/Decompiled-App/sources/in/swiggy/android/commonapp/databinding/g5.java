package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsUIState;
import in.swiggy.android.view.AudioWaveSeekBar;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class g5 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z P;
    public static final SparseIntArray Q;
    public final SwiggyImageView A;
    public final SwiggyImageView B;
    public final AudioWaveSeekBar C;
    public final h5 D;
    public final SwiggyTextView E;
    public final DlsTextView F;
    public final DlsTextView G;
    public in.swiggy.android.mvvm.viewmodels.address.k H;
    public f5 I;
    public f5 J;
    public f5 K;
    public f5 L;
    public f5 M;
    public final com.google.android.material.internal.l N;
    public long O;
    public final SwiggyTextView w;
    public final SwiggyImageView x;
    public final SwiggyImageView y;
    public final SwiggyImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(15);
        P = zVar;
        zVar.Q(0, new String[]{"layout_voice_directions_to_reach_error_view"}, new int[]{11}, new int[]{in.swiggy.android.commonapp.i.layout_voice_directions_to_reach_error_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.directions_to_reach, 12);
        sparseIntArray.put(in.swiggy.android.commonapp.h.cl_start_view, 13);
        sparseIntArray.put(in.swiggy.android.commonapp.h.cl_end_view, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 15, P, Q);
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[1];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[10];
        SwiggyImageView swiggyImageView2 = (SwiggyImageView) objArrX[3];
        SwiggyImageView swiggyImageView3 = (SwiggyImageView) objArrX[5];
        SwiggyImageView swiggyImageView4 = (SwiggyImageView) objArrX[4];
        SwiggyImageView swiggyImageView5 = (SwiggyImageView) objArrX[9];
        AudioWaveSeekBar audioWaveSeekBar = (AudioWaveSeekBar) objArrX[8];
        h5 h5Var = (h5) objArrX[11];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = swiggyTextView;
        this.x = swiggyImageView;
        this.y = swiggyImageView2;
        this.z = swiggyImageView3;
        this.A = swiggyImageView4;
        this.B = swiggyImageView5;
        this.C = audioWaveSeekBar;
        this.D = h5Var;
        this.E = swiggyTextView2;
        this.F = dlsTextView;
        this.G = dlsTextView2;
        this.N = new com.google.android.material.internal.l(this, 16);
        this.O = -1L;
        swiggyTextView.setTag(null);
        swiggyImageView.setTag(null);
        swiggyImageView2.setTag(null);
        swiggyImageView3.setTag(null);
        swiggyImageView4.setTag(null);
        swiggyImageView5.setTag(null);
        audioWaveSeekBar.setTag(null);
        if (h5Var != null) {
            h5Var.f10148k = this;
        }
        relativeLayout.setTag(null);
        swiggyTextView2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                    this.O |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 256;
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
        this.D.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mvvm.viewmodels.address.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mvvm.viewmodels.address.k kVar) {
        this.H = kVar;
        synchronized (this) {
            this.O |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0166  */
    /* JADX WARN: Code duplicated, block: B:105:0x016d  */
    /* JADX WARN: Code duplicated, block: B:106:0x017d  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:74:0x0117  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:80:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x012d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0132  */
    /* JADX WARN: Code duplicated, block: B:86:0x013a  */
    /* JADX WARN: Code duplicated, block: B:87:0x013f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0149  */
    /* JADX WARN: Code duplicated, block: B:92:0x014c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0153  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156  */
    /* JADX WARN: Code duplicated, block: B:99:0x015d A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        int i2;
        int i3;
        int i4;
        int i5;
        VoiceDirectionsUIState voiceDirectionsUIState;
        f5 f5Var;
        f5 f5Var2;
        byte[] bArr;
        f5 f5Var3;
        in.swiggy.android.mvvm.viewmodels.address.k kVar;
        boolean z;
        f5 f5Var4;
        f5 f5Var5;
        String str;
        boolean z2;
        int i6;
        int i7;
        int iIntValue;
        int iIntValue2;
        int i8;
        String str2;
        int iF;
        String str3;
        boolean z3;
        boolean z4;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableFloat observableFloat;
        ObservableField observableField;
        Integer num;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.address.k kVar2 = this.H;
        long j8 = 1919 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 1537) == 0) {
                voiceDirectionsUIState = null;
            } else {
                ObservableField observableField2 = kVar2 != null ? kVar2.t : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    voiceDirectionsUIState = (VoiceDirectionsUIState) observableField2.e();
                } else {
                    voiceDirectionsUIState = null;
                }
            }
            j4 = 1600;
            j5 = 1568;
            if ((j2 & 1536) == 0 || kVar2 == null) {
                j6 = 1552;
                j7 = 1544;
                iIntValue = 0;
                f5Var = null;
                f5Var2 = null;
                f5Var3 = null;
                kVar = null;
                iIntValue2 = 0;
                f5Var4 = null;
                f5Var5 = null;
            } else {
                kVar = kVar2.z;
                j6 = 1552;
                iIntValue2 = ((Number) kVar2.N.getF87262a()).intValue();
                f5Var4 = this.I;
                if (f5Var4 == null) {
                    f5Var4 = new f5(4);
                    this.I = f5Var4;
                }
                f5Var4.b = kVar2;
                j7 = 1544;
                f5Var5 = this.J;
                if (f5Var5 == null) {
                    f5Var5 = new f5(0);
                    this.J = f5Var5;
                }
                f5Var5.b = kVar2;
                f5Var2 = this.K;
                if (f5Var2 == null) {
                    f5Var2 = new f5(1);
                    this.K = f5Var2;
                }
                f5Var2.b = kVar2;
                f5Var = this.L;
                if (f5Var == null) {
                    f5Var = new f5(2);
                    this.L = f5Var;
                }
                f5Var.b = kVar2;
                iIntValue = ((Number) kVar2.M.getF87262a()).intValue();
                f5Var3 = this.M;
                if (f5Var3 == null) {
                    f5Var3 = new f5(3);
                    this.M = f5Var3;
                }
                f5Var3.b = kVar2;
            }
            if ((j2 & 1538) == 0) {
                bArr = null;
            } else {
                ObservableField observableField3 = kVar2 != null ? kVar2.y : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    bArr = (byte[]) observableField3.e();
                } else {
                    bArr = null;
                }
            }
            if ((j2 & 1540) == 0) {
                i8 = 0;
            } else {
                ObservableInt observableInt = kVar2 != null ? kVar2.B : null;
                R(2, observableInt);
                if (observableInt != null) {
                    i8 = observableInt.b;
                } else {
                    i8 = 0;
                }
            }
            if ((j2 & j7) != 0) {
                ObservableField observableField4 = kVar2 != null ? kVar2.x : null;
                j3 = j2;
                R(3, observableField4);
                str2 = observableField4 != null ? (String) observableField4.e() : null;
                if ((j3 & j6) != 0) {
                    if (kVar2 != null) {
                        observableField = kVar2.L;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j3 & 1568) != 0) {
                    if (kVar2 != null) {
                        observableFloat = kVar2.A;
                    } else {
                        observableFloat = null;
                    }
                    str3 = str2;
                    R(5, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                } else {
                    str3 = str2;
                }
                if ((j3 & 1600) == 0) {
                    z3 = false;
                } else {
                    if (kVar2 != null) {
                        observableBoolean2 = kVar2.u;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z3 = observableBoolean2.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j3 & 1792) != 0) {
                    if (kVar2 != null) {
                        observableBoolean = kVar2.p;
                    } else {
                        observableBoolean = null;
                    }
                    z4 = z3;
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z5 = observableBoolean.b;
                        int i9 = iIntValue2;
                        z = z5;
                        i2 = i9;
                        int i10 = i8;
                        i4 = iF;
                        i3 = iIntValue;
                        i5 = i10;
                        f2 = f3;
                        str = str3;
                        z2 = z4;
                    }
                } else {
                    z4 = z3;
                }
                int i11 = i8;
                i4 = iF;
                i3 = iIntValue;
                i5 = i11;
                i2 = iIntValue2;
                f2 = f3;
                str = str3;
                z2 = z4;
                z = false;
            } else {
                j3 = j2;
            }
            if ((j3 & j6) != 0) {
                if (kVar2 != null) {
                    observableField = kVar2.L;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j3 & 1568) != 0) {
                if (kVar2 != null) {
                    observableFloat = kVar2.A;
                } else {
                    observableFloat = null;
                }
                str3 = str2;
                R(5, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
            } else {
                str3 = str2;
            }
            if ((j3 & 1600) == 0) {
                z3 = false;
            } else {
                if (kVar2 != null) {
                    observableBoolean2 = kVar2.u;
                } else {
                    observableBoolean2 = null;
                }
                R(6, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j3 & 1792) != 0) {
                if (kVar2 != null) {
                    observableBoolean = kVar2.p;
                } else {
                    observableBoolean = null;
                }
                z4 = z3;
                R(8, observableBoolean);
                if (observableBoolean != null) {
                    boolean z6 = observableBoolean.b;
                    int i12 = iIntValue2;
                    z = z6;
                    i2 = i12;
                    int i13 = i8;
                    i4 = iF;
                    i3 = iIntValue;
                    i5 = i13;
                    f2 = f3;
                    str = str3;
                    z2 = z4;
                }
            } else {
                z4 = z3;
            }
            int i14 = i8;
            i4 = iF;
            i3 = iIntValue;
            i5 = i14;
            i2 = iIntValue2;
            f2 = f3;
            str = str3;
            z2 = z4;
            z = false;
        } else {
            j3 = j2;
            j4 = 1600;
            j5 = 1568;
            j6 = 1552;
            j7 = 1544;
            f2 = 0.0f;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            voiceDirectionsUIState = null;
            f5Var = null;
            f5Var2 = null;
            bArr = null;
            f5Var3 = null;
            kVar = null;
            z = false;
            f5Var4 = null;
            f5Var5 = null;
            str = null;
            z2 = false;
        }
        if ((j3 & 1792) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j3 & 1536) != 0) {
            com.facebook.appevents.c.o0(this.x, f5Var);
            com.facebook.appevents.c.o0(this.y, f5Var2);
            com.facebook.appevents.c.o0(this.z, f5Var5);
            com.facebook.appevents.c.o0(this.A, f5Var3);
            com.facebook.appevents.c.o0(this.B, f5Var4);
            this.C.setOnSeekBarChangeListener(kVar);
            this.C.setPressedColors(i3);
            this.C.setOuterColor(i2);
            this.D.Z(kVar2);
            com.facebook.appevents.c.o0(this.G, f5Var2);
        }
        if ((j3 & 1537) != 0) {
            SwiggyImageView swiggyImageView = this.x;
            VoiceDirectionsUIState voiceDirectionsUIState2 = VoiceDirectionsUIState.PLAY_AUDIO;
            if (voiceDirectionsUIState.equals(voiceDirectionsUIState2) || voiceDirectionsUIState.equals(VoiceDirectionsUIState.PLAYING_AUDIO) || voiceDirectionsUIState.equals(VoiceDirectionsUIState.DOWNLOADING_AUDIO)) {
                swiggyImageView.setVisibility(0);
            } else {
                swiggyImageView.setVisibility(8);
            }
            SwiggyImageView swiggyImageView2 = this.y;
            VoiceDirectionsUIState voiceDirectionsUIState3 = VoiceDirectionsUIState.RECORD_AUDIO;
            swiggyImageView2.setVisibility(voiceDirectionsUIState.equals(voiceDirectionsUIState3) ? 0 : 8);
            SwiggyImageView swiggyImageView3 = this.z;
            VoiceDirectionsUIState voiceDirectionsUIState4 = VoiceDirectionsUIState.PLAYING_AUDIO;
            swiggyImageView3.setVisibility(voiceDirectionsUIState.equals(voiceDirectionsUIState4) ? 0 : 8);
            SwiggyImageView swiggyImageView4 = this.A;
            VoiceDirectionsUIState voiceDirectionsUIState5 = VoiceDirectionsUIState.DOWNLOADING_AUDIO;
            if (voiceDirectionsUIState.equals(voiceDirectionsUIState5)) {
                swiggyImageView4.setClickable(false);
                swiggyImageView4.setImageResource(in.swiggy.android.commonapp.g.ic_play_disabled);
            } else {
                swiggyImageView4.setImageResource(in.swiggy.android.commonapp.g.ic_play_recording);
                swiggyImageView4.setClickable(true);
                swiggyImageView4.setVisibility(voiceDirectionsUIState.equals(voiceDirectionsUIState2) ? 0 : 8);
            }
            SwiggyImageView swiggyImageView5 = this.B;
            VoiceDirectionsUIState voiceDirectionsUIState6 = VoiceDirectionsUIState.RECORDING_AUDIO;
            swiggyImageView5.setVisibility(voiceDirectionsUIState.equals(voiceDirectionsUIState6) ? 0 : 8);
            AudioWaveSeekBar audioWaveSeekBar = this.C;
            if (voiceDirectionsUIState.equals(voiceDirectionsUIState6) || voiceDirectionsUIState.equals(voiceDirectionsUIState2) || voiceDirectionsUIState.equals(voiceDirectionsUIState4)) {
                audioWaveSeekBar.setVisibility(0);
            } else {
                audioWaveSeekBar.setVisibility(8);
            }
            this.E.setVisibility(voiceDirectionsUIState.equals(voiceDirectionsUIState5) ? 0 : 8);
            DlsTextView dlsTextView = this.F;
            if (voiceDirectionsUIState.equals(voiceDirectionsUIState6) || voiceDirectionsUIState.equals(voiceDirectionsUIState2) || voiceDirectionsUIState.equals(voiceDirectionsUIState4)) {
                i6 = 8;
                i7 = 0;
                dlsTextView.setVisibility(0);
            } else {
                i6 = 8;
                dlsTextView.setVisibility(8);
                i7 = 0;
            }
            DlsTextView dlsTextView2 = this.G;
            if (voiceDirectionsUIState.equals(voiceDirectionsUIState3)) {
                i6 = i7;
            }
            dlsTextView2.setVisibility(i6);
        }
        if ((j3 & 1538) != 0) {
            this.C.setWaveform(bArr);
        }
        if ((j3 & 1540) != 0) {
            this.C.setDuration(i5);
        }
        if ((j3 & j6) != 0) {
            this.C.setBackgroundColors(i4);
        }
        if ((j3 & j5) != 0) {
            this.C.setProgress(f2);
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.z0(this.D.f10142e, z2);
        }
        if ((j3 & j7) != 0) {
            com.bumptech.glide.d.y0(this.F, str);
        }
        if ((j3 & FileUtils.ONE_KB) != 0) {
            com.bumptech.glide.d.z0(this.F, null, this.N);
        }
        this.D.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.O != 0) {
                    return true;
                }
                return this.D.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = FileUtils.ONE_KB;
        }
        this.D.t();
        C();
    }
}
