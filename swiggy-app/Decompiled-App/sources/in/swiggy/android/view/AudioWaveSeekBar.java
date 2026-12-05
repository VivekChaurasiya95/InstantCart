package in.swiggy.android.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsUIState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public class AudioWaveSeekBar extends View {
    public static Paint p;
    public static Paint q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68138a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f68139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f68141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f68142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f68144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f68145i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f68146j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f68147k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f68148l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f68149m;
    public int n;
    public int o;

    public AudioWaveSeekBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f68140d = 0;
        this.f68143g = 0;
        this.f68145i = false;
        this.f68146j = false;
        this.f68148l = Color.parseColor("#80282C3F");
        this.f68149m = Color.parseColor("#E46D47");
        this.n = Color.parseColor("#E46D47");
        this.f68142f = context;
        if (p == null) {
            p = new Paint();
            q = new Paint();
        }
    }

    public static float a(float f2, Context context) {
        return f2 * context.getResources().getDisplayMetrics().density;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        byte[] bArr;
        super.onDraw(canvas);
        if (this.f68144h == null || (i2 = this.f68138a) == 0) {
            return;
        }
        float f2 = 3.0f;
        Context context = this.f68142f;
        float fA = i2 / a(3.0f, context);
        if (fA <= 0.1f) {
            return;
        }
        int i3 = 0;
        byte b = this.f68144h[0];
        int i4 = 1;
        byte b2 = b == 0 ? (byte) 1 : b;
        while (true) {
            bArr = this.f68144h;
            if (i4 >= bArr.length) {
                break;
            }
            byte b3 = bArr[i4];
            if (b3 > b2) {
                b2 = b3;
            }
            if (b3 < b) {
                b = b3;
            }
            i4++;
        }
        int length = bArr.length;
        float f3 = length / fA;
        p.setColor(this.f68145i ? this.n : this.f68148l);
        q.setColor(this.f68149m);
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            if (i5 == i6) {
                int i8 = i3;
                int i9 = i6;
                while (i6 == i9) {
                    f4 += f3;
                    i9 = (int) f4;
                    i8++;
                }
                int i10 = (this.f68144h[i5] - b) % (b2 + 1);
                int i11 = i3;
                while (i11 < i8) {
                    float fA2 = a(4.0f, context) * i7;
                    if (fA2 >= this.f68140d || a(f2, context) + fA2 >= this.f68140d) {
                        canvas.drawRoundRect(fA2, this.b - Math.max(a(3.0f, context), (this.b * i10) / b2), a(3.0f, context) + fA2, Math.max(a(3.0f, context), (this.b * i10) / b2) + this.b, 50.0f, 50.0f, p);
                        if (fA2 < this.f68140d) {
                            canvas.drawRoundRect(fA2, this.b - Math.max(a(3.0f, context), (this.b * i10) / b2), this.f68140d, Math.max(a(3.0f, context), (this.b * i10) / b2) + this.b, 50.0f, 50.0f, q);
                        }
                        i7++;
                        i11++;
                        f4 = f4;
                        f2 = 3.0f;
                    } else {
                        canvas.drawRoundRect(fA2, this.b - Math.max(a(f2, context), (this.b * i10) / b2), a(3.0f, context) + fA2, Math.max(a(3.0f, context), (this.b * i10) / b2) + this.b, 50.0f, 50.0f, q);
                    }
                    i7++;
                    i11++;
                    f4 = f4;
                    f2 = 3.0f;
                }
                i6 = i9;
            }
            i5++;
            f2 = 3.0f;
            i3 = 0;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.f68138a = i4 - i2;
        this.b = (i5 - i3) / 2;
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        String str;
        String strU;
        boolean z;
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO > x || x > this.f68138a || y < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || y > this.b) {
                z = false;
            } else {
                this.f68139c = x;
                this.f68145i = true;
                this.f68143g = (int) (x - this.f68140d);
                this.f68146j = false;
                z = true;
            }
        } else if (action == 1 || action == 3) {
            if (this.f68145i) {
                if (action == 1 && (aVar = this.f68147k) != null) {
                    int i2 = (int) ((this.f68140d / this.f68138a) * this.o);
                    in.swiggy.android.mvvm.viewmodels.address.k kVar = (in.swiggy.android.mvvm.viewmodels.address.k) aVar;
                    VoiceDirectionsUIState voiceDirectionsUIState = (VoiceDirectionsUIState) kVar.t.b;
                    if (Intrinsics.e(voiceDirectionsUIState != null ? Boolean.valueOf(voiceDirectionsUIState.equals(VoiceDirectionsUIState.PLAYING_AUDIO)) : null, Boolean.TRUE)) {
                        MediaPlayer mediaPlayer = kVar.C;
                        if (mediaPlayer != null) {
                            mediaPlayer.seekTo(i2);
                        }
                        String strValueOf = String.valueOf(in.swiggy.android.accounts.utils.b.n(kVar.S3()));
                        if (kVar.P) {
                            strValueOf = String.valueOf(kVar.F);
                        }
                        String str2 = strValueOf;
                        String str3 = kVar.Q;
                        String str4 = !kVar.P ? "downloaded" : "recorded";
                        if (kVar.G) {
                            MediaPlayer mediaPlayer2 = kVar.C;
                            strU = in.swiggy.android.accounts.utils.b.u(mediaPlayer2 != null ? mediaPlayer2.getCurrentPosition() : 0L);
                            str = "resume";
                        } else {
                            str = "beginning";
                            strU = "00";
                        }
                        kVar.s.b(str4, str, strU, str3, str2);
                        in.swiggy.android.utils.c.g(kVar.f58057g, "voice-directions-seek", kVar.s, kVar.n, kVar.T3());
                    }
                }
                this.f68145i = false;
                z = true;
            } else {
                z = false;
            }
        } else if (action == 2 && this.f68145i) {
            if (this.f68146j) {
                int i3 = (int) (x - this.f68143g);
                this.f68140d = i3;
                if (i3 < 0) {
                    this.f68140d = 0;
                } else {
                    int i4 = this.f68138a;
                    if (i3 > i4) {
                        this.f68140d = i4;
                    }
                }
            }
            float f2 = this.f68139c;
            if (f2 != -1.0f && Math.abs(x - f2) > 0.07874016f * this.f68142f.getResources().getDisplayMetrics().density) {
                View view = this.f68141e;
                if (view != null && view.getParent() != null) {
                    this.f68141e.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f68146j = true;
                this.f68139c = -1.0f;
            }
            z = true;
        } else {
            z = false;
        }
        if (z) {
            invalidate();
        }
        return z || super.onTouchEvent(motionEvent);
    }

    public void setBackgroundColors(int i2) {
        this.f68148l = i2;
    }

    public void setDuration(int i2) {
        this.o = i2;
    }

    public void setOnSeekBarChangeListener(a aVar) {
        this.f68147k = aVar;
    }

    public void setOuterColor(int i2) {
        this.f68149m = i2;
    }

    public void setParentView(View view) {
        this.f68141e = view;
    }

    public void setPressedColors(int i2) {
        this.n = i2;
    }

    public void setProgress(float f2) {
        int i2 = this.o;
        int iCeil = (int) Math.ceil(this.f68138a * (i2 != 0 ? f2 / i2 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f68140d = iCeil;
        if (iCeil < 0) {
            this.f68140d = 0;
        } else {
            int i3 = this.f68138a;
            if (iCeil > i3) {
                this.f68140d = i3;
            }
        }
        invalidate();
    }

    public void setWaveform(byte[] bArr) {
        this.f68144h = bArr;
        invalidate();
    }

    public AudioWaveSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AudioWaveSeekBar(Context context) {
        this(context, null);
    }
}
