package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends View implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19382a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f19383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f19384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19385e;

    public c(Context context, int i2) {
        super(context, null);
        this.f19382a = new ArrayList();
        this.b = Collections.EMPTY_LIST;
        this.f19383c = 0.0533f;
        this.f19384d = d.f19395g;
        this.f19385e = 0.08f;
    }

    @Override // com.google.android.exoplayer2.ui.w0
    public final void a(List list, d dVar, float f2, float f3) {
        this.b = list;
        this.f19384d = dVar;
        this.f19383c = f2;
        this.f19385e = f3;
        while (true) {
            ArrayList arrayList = this.f19382a;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new v0(getContext()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0461  */
    /* JADX WARN: Code duplicated, block: B:188:0x0464  */
    /* JADX WARN: Code duplicated, block: B:190:0x0467  */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f2;
        int i2;
        int i3;
        boolean z;
        float f3;
        int i4;
        float f4;
        int i5;
        int iMax;
        int iMin;
        int iRound;
        int i6;
        c cVar = this;
        List list = cVar.b;
        if (list.isEmpty()) {
            return;
        }
        int height = cVar.getHeight();
        int paddingLeft = cVar.getPaddingLeft();
        int paddingTop = cVar.getPaddingTop();
        int width = cVar.getWidth() - cVar.getPaddingRight();
        int paddingBottom = height - cVar.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i7 = paddingBottom - paddingTop;
        float fI = in.swiggy.android.dodineoutwidgets.di.a.I(cVar.f19383c, 0, height, i7);
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (fI <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        int size = list.size();
        int i8 = 0;
        while (i8 < size) {
            com.google.android.exoplayer2.text.b bVarA = (com.google.android.exoplayer2.text.b) list.get(i8);
            float f6 = f5;
            if (bVarA.p != Integer.MIN_VALUE) {
                com.google.android.exoplayer2.text.a aVarA = bVarA.a();
                aVarA.f18986h = -3.4028235E38f;
                aVarA.f18987i = Integer.MIN_VALUE;
                aVarA.f18981c = null;
                int i9 = bVarA.f18996f;
                float f7 = bVarA.f18995e;
                if (i9 == 0) {
                    aVarA.f18983e = 1.0f - f7;
                    i6 = 0;
                    aVarA.f18984f = 0;
                } else {
                    i6 = 0;
                    aVarA.f18983e = (-f7) - 1.0f;
                    aVarA.f18984f = 1;
                }
                int i10 = bVarA.f18997g;
                if (i10 == 0) {
                    aVarA.f18985g = 2;
                } else if (i10 == 2) {
                    aVarA.f18985g = i6;
                }
                bVarA = aVarA.a();
            }
            float fI2 = in.swiggy.android.dodineoutwidgets.di.a.I(bVarA.o, bVarA.n, height, i7);
            v0 v0Var = (v0) cVar.f19382a.get(i8);
            d dVar = cVar.f19384d;
            List list2 = list;
            float f8 = cVar.f19385e;
            TextPaint textPaint = v0Var.f19469f;
            int i11 = height;
            Bitmap bitmap = bVarA.f18994d;
            int i12 = i7;
            float f9 = bVarA.f19001k;
            int i13 = size;
            float f10 = bVarA.f19000j;
            int i14 = i8;
            int i15 = bVarA.f18999i;
            float f11 = bVarA.f18998h;
            int i16 = bVarA.f18997g;
            float f12 = fI;
            int i17 = bVarA.f18996f;
            float f13 = bVarA.f18995e;
            Layout.Alignment alignment = bVarA.b;
            CharSequence charSequence = bVarA.f18992a;
            boolean z2 = bitmap == null;
            if (z2) {
                if (TextUtils.isEmpty(charSequence)) {
                    paddingLeft = paddingLeft;
                    paddingTop = paddingTop;
                    z = false;
                } else {
                    f2 = f11;
                    i2 = bVarA.f19002l ? bVarA.f19003m : dVar.f19397c;
                }
                i8 = i14 + 1;
                cVar = this;
                f5 = f6;
                list = list2;
                height = i11;
                i7 = i12;
                size = i13;
                fI = f12;
                paddingLeft = paddingLeft;
                paddingTop = paddingTop;
            } else {
                f2 = f11;
                i2 = -16777216;
            }
            CharSequence charSequence2 = v0Var.f19472i;
            if ((charSequence2 == charSequence || (charSequence2 != null && charSequence2.equals(charSequence))) && com.google.android.exoplayer2.util.x.a(v0Var.f19473j, alignment) && v0Var.f19474k == bitmap && v0Var.f19475l == f13 && v0Var.f19476m == i17) {
                i3 = i16;
                if (Integer.valueOf(v0Var.n).equals(Integer.valueOf(i3)) && v0Var.o == f2 && Integer.valueOf(v0Var.p).equals(Integer.valueOf(i15)) && v0Var.q == f10 && v0Var.r == f9 && v0Var.s == dVar.f19396a && v0Var.t == dVar.b && v0Var.u == i2 && v0Var.w == dVar.f19398d && v0Var.v == dVar.f19399e && com.google.android.exoplayer2.util.x.a(textPaint.getTypeface(), dVar.f19400f) && v0Var.x == f12 && v0Var.y == fI2 && v0Var.z == f8 && v0Var.A == paddingLeft && v0Var.B == paddingTop && v0Var.C == width && v0Var.D == paddingBottom) {
                    v0Var.a(canvas, z2);
                    paddingLeft = paddingLeft;
                    paddingTop = paddingTop;
                    z = false;
                }
                i8 = i14 + 1;
                cVar = this;
                f5 = f6;
                list = list2;
                height = i11;
                i7 = i12;
                size = i13;
                fI = f12;
                paddingLeft = paddingLeft;
                paddingTop = paddingTop;
            } else {
                i3 = i16;
            }
            v0Var.f19472i = charSequence;
            v0Var.f19473j = alignment;
            v0Var.f19474k = bitmap;
            v0Var.f19475l = f13;
            v0Var.f19476m = i17;
            v0Var.n = i3;
            v0Var.o = f2;
            v0Var.p = i15;
            v0Var.q = f10;
            v0Var.r = f9;
            v0Var.s = dVar.f19396a;
            v0Var.t = dVar.b;
            v0Var.u = i2;
            v0Var.w = dVar.f19398d;
            v0Var.v = dVar.f19399e;
            textPaint.setTypeface(dVar.f19400f);
            v0Var.x = f12;
            v0Var.y = fI2;
            v0Var.z = f8;
            v0Var.A = paddingLeft;
            v0Var.B = paddingTop;
            v0Var.C = width;
            v0Var.D = paddingBottom;
            if (z2) {
                v0Var.f19472i.getClass();
                CharSequence charSequence3 = v0Var.f19472i;
                SpannableStringBuilder spannableStringBuilder = charSequence3 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence3 : new SpannableStringBuilder(v0Var.f19472i);
                int i18 = v0Var.C - v0Var.A;
                int i19 = v0Var.D - v0Var.B;
                textPaint.setTextSize(v0Var.x);
                int i20 = (int) ((v0Var.x * 0.125f) + 0.5f);
                int i21 = i20 * 2;
                int i22 = i18 - i21;
                float f14 = v0Var.q;
                if (f14 != -3.4028235E38f) {
                    i22 = (int) (i22 * f14);
                }
                int i23 = i22;
                if (i23 <= 0) {
                    LogInstrumentation.w("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
                    f12 = f12;
                    paddingLeft = paddingLeft;
                    paddingTop = paddingTop;
                } else {
                    f12 = f12;
                    if (v0Var.y > f6) {
                        i5 = 0;
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) v0Var.y), 0, spannableStringBuilder.length(), 16711680);
                    } else {
                        i5 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    if (v0Var.w == 1) {
                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(i5, spannableStringBuilder2.length(), ForegroundColorSpan.class);
                        int i24 = 0;
                        for (int length = foregroundColorSpanArr.length; i24 < length; length = length) {
                            spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i24]);
                            i24++;
                        }
                    }
                    if (Color.alpha(v0Var.t) > 0) {
                        int i25 = v0Var.w;
                        if (i25 == 0 || i25 == 2) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(v0Var.t), 0, spannableStringBuilder.length(), 16711680);
                        } else {
                            spannableStringBuilder2.setSpan(new BackgroundColorSpan(v0Var.t), 0, spannableStringBuilder2.length(), 16711680);
                        }
                    }
                    Layout.Alignment alignment2 = v0Var.f19473j;
                    if (alignment2 == null) {
                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                    }
                    Layout.Alignment alignment3 = alignment2;
                    SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder;
                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder3, r2, i23, alignment3, v0Var.f19467d, v0Var.f19468e, true);
                    v0Var.E = staticLayout;
                    int height2 = staticLayout.getHeight();
                    int lineCount = v0Var.E.getLineCount();
                    int i26 = 0;
                    int iMax2 = 0;
                    while (i26 < lineCount) {
                        iMax2 = Math.max((int) Math.ceil(v0Var.E.getLineWidth(i26)), iMax2);
                        i26++;
                        height2 = height2;
                        lineCount = lineCount;
                        spannableStringBuilder2 = spannableStringBuilder2;
                    }
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    int i27 = height2;
                    int i28 = ((v0Var.q == -3.4028235E38f || iMax2 >= i23) ? iMax2 : i23) + i21;
                    float f15 = v0Var.o;
                    if (f15 != -3.4028235E38f) {
                        int iRound2 = Math.round(i18 * f15);
                        int i29 = v0Var.A;
                        int i30 = iRound2 + i29;
                        int i31 = v0Var.p;
                        if (i31 == 1) {
                            i30 = ((i30 * 2) - i28) / 2;
                        } else if (i31 == 2) {
                            i30 -= i28;
                        }
                        iMax = Math.max(i30, i29);
                        iMin = Math.min(iMax + i28, v0Var.C);
                    } else {
                        iMax = v0Var.A + ((i18 - i28) / 2);
                        iMin = iMax + i28;
                    }
                    int i32 = iMin - iMax;
                    if (i32 <= 0) {
                        LogInstrumentation.w("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                    } else {
                        float f16 = v0Var.f19475l;
                        if (f16 != -3.4028235E38f) {
                            if (v0Var.f19476m == 0) {
                                iRound = Math.round(i19 * f16) + v0Var.B;
                                int i33 = v0Var.n;
                                if (i33 == 2) {
                                    iRound -= i27;
                                } else if (i33 == 1) {
                                    iRound = ((iRound * 2) - i27) / 2;
                                }
                                z = false;
                            } else {
                                z = false;
                                int lineBottom = v0Var.E.getLineBottom(0) - v0Var.E.getLineTop(0);
                                float f17 = v0Var.f19475l;
                                iRound = f17 >= f6 ? Math.round(f17 * lineBottom) + v0Var.B : (Math.round((f17 + 1.0f) * lineBottom) + v0Var.D) - i27;
                            }
                            int i34 = iRound + i27;
                            int i35 = v0Var.D;
                            if (i34 > i35) {
                                iRound = i35 - i27;
                            } else {
                                int i36 = v0Var.B;
                                if (iRound < i36) {
                                    iRound = i36;
                                }
                            }
                        } else {
                            z = false;
                            iRound = (v0Var.D - i27) - ((int) (i19 * v0Var.z));
                        }
                        v0Var.E = new StaticLayout(spannableStringBuilder3, r2, i32, alignment3, v0Var.f19467d, v0Var.f19468e, true);
                        v0Var.F = new StaticLayout(spannableStringBuilder4, textPaint, i32, alignment3, v0Var.f19467d, v0Var.f19468e, true);
                        v0Var.G = iMax;
                        v0Var.H = iRound;
                        v0Var.I = i20;
                    }
                }
                z = false;
            } else {
                f12 = f12;
                paddingLeft = paddingLeft;
                paddingTop = paddingTop;
                z = false;
                v0Var.f19474k.getClass();
                Bitmap bitmap2 = v0Var.f19474k;
                int i37 = v0Var.C;
                int i38 = v0Var.A;
                int i39 = v0Var.D;
                int i40 = v0Var.B;
                float f18 = i37 - i38;
                float f19 = (v0Var.o * f18) + i38;
                float f20 = i39 - i40;
                float f21 = (v0Var.f19475l * f20) + i40;
                int iRound3 = Math.round(f18 * v0Var.q);
                float f22 = v0Var.r;
                int iRound4 = f22 != -3.4028235E38f ? Math.round(f20 * f22) : Math.round((bitmap2.getHeight() / bitmap2.getWidth()) * iRound3);
                int i41 = v0Var.p;
                if (i41 == 2) {
                    f3 = iRound3;
                } else {
                    if (i41 == 1) {
                        f3 = iRound3 / 2;
                    }
                    int iRound5 = Math.round(f19);
                    i4 = v0Var.n;
                    if (i4 == 2) {
                        f4 = iRound4;
                    } else {
                        if (i4 == 1) {
                            f4 = iRound4 / 2;
                        }
                        int iRound6 = Math.round(f21);
                        v0Var.J = new Rect(iRound5, iRound6, iRound3 + iRound5, iRound4 + iRound6);
                    }
                    f21 -= f4;
                    int iRound7 = Math.round(f21);
                    v0Var.J = new Rect(iRound5, iRound7, iRound3 + iRound5, iRound4 + iRound7);
                }
                f19 -= f3;
                int iRound8 = Math.round(f19);
                i4 = v0Var.n;
                if (i4 == 2) {
                    f4 = iRound4;
                } else {
                    if (i4 == 1) {
                        f4 = iRound4 / 2;
                    }
                    int iRound9 = Math.round(f21);
                    v0Var.J = new Rect(iRound8, iRound9, iRound3 + iRound8, iRound4 + iRound9);
                }
                f21 -= f4;
                int iRound10 = Math.round(f21);
                v0Var.J = new Rect(iRound8, iRound10, iRound3 + iRound8, iRound4 + iRound10);
            }
            v0Var.a(canvas, z2);
            i8 = i14 + 1;
            cVar = this;
            f5 = f6;
            list = list2;
            height = i11;
            i7 = i12;
            size = i13;
            fI = f12;
            paddingLeft = paddingLeft;
            paddingTop = paddingTop;
        }
    }
}
