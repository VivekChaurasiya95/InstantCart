package androidx.compose.foundation.gestures;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.View;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource$RtspPlaybackException;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.Xof;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 implements com.google.android.exoplayer2.mediacodec.q, com.google.android.exoplayer2.source.e1, androidx.core.view.accessibility.p, in.swiggy.android.dls.imageloading.f, in.swiggy.android.commonsui.view.storyView.progress.a, in.swiggy.android.dls.imageloading.b, rx.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3387a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3388c;

    public k0(Context context, XmlResourceParser xmlResourceParser) {
        this.f3387a = 2;
        this.b = -1;
        this.f3388c = new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.u.StateSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == androidx.constraintlayout.widget.u.StateSet_defaultState) {
                this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlResourceParser.getEventType();
            androidx.constraintlayout.widget.w wVar = null;
            while (eventType != 1) {
                String str = "StateSet";
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                wVar = new androidx.constraintlayout.widget.w(context, xmlResourceParser);
                                ((SparseArray) this.f3388c).put(wVar.f9545a, wVar);
                                continue;
                            }
                            break;
                        case 1301459538:
                            str = "LayoutDescription";
                            break;
                        case 1382829617:
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                androidx.constraintlayout.widget.x xVar = new androidx.constraintlayout.widget.x(context, xmlResourceParser);
                                if (wVar != null) {
                                    wVar.b.add(xVar);
                                }
                            } else {
                                continue;
                            }
                            break;
                        default:
                            continue;
                    }
                    name.equals(str);
                } else if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e3);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public boolean B() {
        return true;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        ((Function1) this.f3388c).invoke(null);
    }

    @Override // com.google.android.exoplayer2.source.e1
    public void a() throws RtspMediaSource$RtspPlaybackException {
        RtspMediaSource$RtspPlaybackException rtspMediaSource$RtspPlaybackException = ((com.google.android.exoplayer2.source.rtsp.r) this.f3388c).f18787l;
        if (rtspMediaSource$RtspPlaybackException != null) {
            throw rtspMediaSource$RtspPlaybackException;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public MediaCodecInfo b(int i2) {
        if (((MediaCodecInfo[]) this.f3388c) == null) {
            this.f3388c = new MediaCodecList(this.b).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f3388c)[i2];
    }

    public byte[] c(byte[] bArr, byte[] bArr2) {
        String str;
        if (bArr.length != this.b) {
            str = "wrong key length";
        } else {
            if (bArr2.length == 32) {
                return g(3, bArr, bArr2);
            }
            str = "wrong address length";
        }
        com.google.gson.internal.c.t(str);
        return null;
    }

    public void d(String str) {
        String[] strArr = (String[]) this.f3388c;
        if (strArr == null) {
            String[] strArr2 = new String[4];
            for (int i2 = 0; i2 < 4; i2++) {
                strArr2[i2] = "";
            }
            this.f3388c = strArr2;
        } else if (this.b + 1 == strArr.length) {
            strArr.getClass();
            int length = strArr.length * 2;
            String[] strArr3 = new String[length];
            for (int i3 = 0; i3 < length; i3++) {
                strArr3[i3] = "";
            }
            String[] strArr4 = (String[]) this.f3388c;
            strArr4.getClass();
            String[] strArr5 = (String[]) this.f3388c;
            strArr5.getClass();
            kotlin.collections.u.g(strArr4, 0, strArr3, 0, strArr5.length);
            this.f3388c = strArr3;
        }
        String[] strArr6 = (String[]) this.f3388c;
        if (strArr6 != null) {
            int i4 = this.b;
            this.b = i4 + 1;
            strArr6[i4] = str;
        }
    }

    public void e(char c2) {
        int i2 = this.b + 1;
        this.b = i2;
        char[] cArr = (char[]) this.f3388c;
        if (cArr.length <= i2) {
            char[] cArr2 = new char[(cArr.length * 2) + 1];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.f3388c = cArr2;
        }
        ((char[]) this.f3388c)[this.b] = c2;
    }

    @Override // rx.c
    public Object f(rx.j jVar) {
        rx.internal.operators.d dVar = new rx.internal.operators.d((rx.i) this.f3388c, jVar, this.b);
        in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar2 = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(dVar, 8);
        rx.j jVar2 = dVar.f90990e;
        jVar2.f(dVar2);
        rx.internal.util.f fVar = jVar2.f91066a;
        fVar.c(dVar.f90991f);
        fVar.c(dVar);
        return dVar;
    }

    public byte[] g(int i2, byte[] bArr, byte[] bArr2) {
        long j2 = i2;
        int i3 = this.b;
        byte[] bArrA0 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.a0(i3, j2);
        ExtendedDigest extendedDigest = (ExtendedDigest) this.f3388c;
        extendedDigest.update(bArrA0, 0, bArrA0.length);
        extendedDigest.update(bArr, 0, bArr.length);
        extendedDigest.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[i3];
        if (extendedDigest instanceof Xof) {
            ((Xof) extendedDigest).doFinal(bArr3, 0, i3);
            return bArr3;
        }
        extendedDigest.doFinal(bArr3, 0);
        return bArr3;
    }

    public boolean h() {
        return ((com.airbnb.lottie.utils.b) this.f3388c) != null;
    }

    public long i(com.google.android.exoplayer2.extractor.g gVar) {
        com.bumptech.glide.util.a aVar = (com.bumptech.glide.util.a) this.f3388c;
        int i2 = 0;
        gVar.i(aVar.f15602a, 0, 1, false);
        int i3 = aVar.f15602a[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while ((i3 & i4) == 0) {
            i4 >>= 1;
            i5++;
        }
        int i6 = i3 & (~i4);
        gVar.i(aVar.f15602a, 1, i5, false);
        while (i2 < i5) {
            i2++;
            i6 = (aVar.f15602a[i2] & 255) + (i6 << 8);
        }
        this.b = i5 + 1 + this.b;
        return i6;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public boolean isReady() {
        com.google.android.exoplayer2.source.rtsp.r rVar = (com.google.android.exoplayer2.source.rtsp.r) this.f3388c;
        int i2 = this.b;
        if (rVar.q) {
            return false;
        }
        com.google.android.exoplayer2.source.rtsp.q qVar = (com.google.android.exoplayer2.source.rtsp.q) rVar.f18780e.get(i2);
        return qVar.f18773c.s(qVar.f18774d);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        Function1 function1 = (Function1) this.f3388c;
        try {
            function1.invoke(ColorStateList.valueOf(this.b));
        } catch (Exception unused) {
            function1.invoke(null);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public boolean k(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // com.google.android.exoplayer2.source.e1
    public int l(long j2) {
        com.google.android.exoplayer2.source.rtsp.r rVar = (com.google.android.exoplayer2.source.rtsp.r) this.f3388c;
        int i2 = this.b;
        if (rVar.q) {
            return -3;
        }
        com.google.android.exoplayer2.source.rtsp.q qVar = (com.google.android.exoplayer2.source.rtsp.q) rVar.f18780e.get(i2);
        com.google.android.exoplayer2.source.d1 d1Var = qVar.f18773c;
        int iQ = d1Var.q(j2, qVar.f18774d);
        d1Var.B(iQ);
        return iQ;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    public int m(int i2) {
        SparseArray sparseArray = (SparseArray) this.f3388c;
        int i3 = 0;
        if (-1 == i2) {
            androidx.constraintlayout.widget.w wVar = i2 == -1 ? (androidx.constraintlayout.widget.w) sparseArray.valueAt(0) : (androidx.constraintlayout.widget.w) sparseArray.get(-1);
            if (wVar != null) {
                ArrayList arrayList = wVar.b;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = -1;
                        break;
                    }
                    androidx.constraintlayout.widget.x xVar = (androidx.constraintlayout.widget.x) arrayList.get(i3);
                    float f2 = xVar.f9549d;
                    float f3 = xVar.f9548c;
                    float f4 = xVar.b;
                    float f5 = xVar.f9547a;
                    if ((Float.isNaN(f5) || -1.0f >= f5) && ((Float.isNaN(f4) || -1.0f >= f4) && ((Float.isNaN(f3) || -1.0f <= f3) && (Float.isNaN(f2) || -1.0f <= f2)))) {
                        break;
                    }
                    i3++;
                }
                if (-1 != i3) {
                    return i3 == -1 ? wVar.f9546c : ((androidx.constraintlayout.widget.x) arrayList.get(i3)).f9550e;
                }
            }
        } else {
            androidx.constraintlayout.widget.w wVar2 = (androidx.constraintlayout.widget.w) sparseArray.get(i2);
            if (wVar2 != null) {
                ArrayList arrayList2 = wVar2.b;
                while (i3 < arrayList2.size()) {
                    androidx.constraintlayout.widget.x xVar2 = (androidx.constraintlayout.widget.x) arrayList2.get(i3);
                    float f6 = xVar2.f9549d;
                    float f7 = xVar2.f9548c;
                    float f8 = xVar2.b;
                    float f9 = xVar2.f9547a;
                    if ((Float.isNaN(f9) || -1.0f >= f9) && ((Float.isNaN(f8) || -1.0f >= f8) && ((Float.isNaN(f7) || -1.0f <= f7) && (Float.isNaN(f6) || -1.0f <= f6)))) {
                        return i3 == -1 ? wVar2.f9546c : ((androidx.constraintlayout.widget.x) arrayList2.get(i3)).f9550e;
                    }
                    i3++;
                }
                i3 = -1;
                if (i3 == -1) {
                }
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public boolean n(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public int o() {
        if (((MediaCodecInfo[]) this.f3388c) == null) {
            this.f3388c = new MediaCodecList(this.b).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f3388c).length;
    }

    @Override // androidx.core.view.accessibility.p
    public boolean p(View view) {
        ((BottomSheetBehavior) this.f3388c).L(this.b);
        return true;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public int q(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2) {
        com.google.android.exoplayer2.source.rtsp.r rVar = (com.google.android.exoplayer2.source.rtsp.r) this.f3388c;
        int i3 = this.b;
        if (rVar.q) {
            return -3;
        }
        com.google.android.exoplayer2.source.rtsp.q qVar = (com.google.android.exoplayer2.source.rtsp.q) rVar.f18780e.get(i3);
        return qVar.f18773c.x(jVar, eVar, i2, qVar.f18774d);
    }

    public void r(int i2, boolean z) {
        in.swiggy.android.blpathways.viewmodel.a aVar;
        if (i2 < 0) {
            i2 = 0;
        }
        if (z || this.b != i2) {
            this.b = i2;
            WeakReference weakReference = (WeakReference) this.f3388c;
            if (weakReference == null || (aVar = (in.swiggy.android.blpathways.viewmodel.a) weakReference.get()) == null) {
                return;
            }
            aVar.setVerticalIconScrollOffset(i2);
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        in.swiggy.android.menu.header.o oVar = (in.swiggy.android.menu.header.o) this.f3388c;
        oVar.f55954l.put(Integer.valueOf(this.b), drawable);
        oVar.f55952j++;
        oVar.R3();
    }

    public String toString() {
        switch (this.f3387a) {
            case 9:
                return new String((char[]) this.f3388c, 0, this.b + 1);
            case 17:
                StringBuilder sb = new StringBuilder();
                switch (this.b) {
                    case -1:
                        sb.append("END OF FILE");
                        break;
                    case 0:
                        sb.append("VALUE(");
                        sb.append(this.f3388c);
                        sb.append(")");
                        break;
                    case 1:
                        sb.append("LEFT BRACE({)");
                        break;
                    case 2:
                        sb.append("RIGHT BRACE(})");
                        break;
                    case 3:
                        sb.append("LEFT SQUARE([)");
                        break;
                    case 4:
                        sb.append("RIGHT SQUARE(])");
                        break;
                    case 5:
                        sb.append("COMMA(,)");
                        break;
                    case 6:
                        sb.append("COLON(:)");
                        break;
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        in.swiggy.android.menu.header.o oVar = (in.swiggy.android.menu.header.o) this.f3388c;
        oVar.f55952j++;
        oVar.R3();
    }

    public /* synthetic */ k0(int i2, boolean z) {
        this.f3387a = i2;
    }

    public /* synthetic */ k0(Object obj, int i2, int i3) {
        this.f3387a = i3;
        this.f3388c = obj;
        this.b = i2;
    }

    public k0(int i2, Object obj) {
        this.f3387a = 17;
        this.b = i2;
        this.f3388c = obj;
    }

    public k0(int i2) {
        this.f3387a = i2;
        switch (i2) {
            case 4:
                this.f3388c = new com.bumptech.glide.util.a(8);
                break;
            default:
                this.b = 255;
                this.f3388c = null;
                break;
        }
    }

    public k0(int i2, org.bouncycastle.asn1.k kVar) {
        this.f3387a = 16;
        if (kVar == null) {
            com.google.gson.internal.c.s("digest == null");
            throw null;
        }
        this.f3388c = org.bouncycastle.pqc.crypto.xmss.c.a(kVar);
        this.b = i2;
    }

    public k0(rx.i iVar, int i2) {
        this.f3387a = 18;
        this.f3388c = iVar;
        this.b = i2 <= 0 ? rx.internal.util.e.b : i2;
    }

    public k0(boolean z, boolean z2) {
        this.f3387a = 5;
        this.b = (z || z2) ? 1 : 0;
    }
}
