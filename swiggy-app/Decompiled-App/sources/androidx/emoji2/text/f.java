package androidx.emoji2.text;

import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f10565a;
    public volatile org.jose4j.jwa.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile androidx.appcompat.view.f f10566c;

    public f(i iVar) {
        this.f10565a = iVar;
    }

    public final int a(int i2, CharSequence charSequence) {
        org.jose4j.jwa.e eVar = this.b;
        eVar.getClass();
        if (i2 < 0 || i2 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            x[] xVarArr = (x[]) spanned.getSpans(i2, i2 + 1, x.class);
            if (xVarArr.length > 0) {
                return spanned.getSpanStart(xVarArr[0]);
            }
        }
        return ((p) eVar.D(charSequence, Math.max(0, i2 - 16), Math.min(charSequence.length(), i2 + 16), Integer.MAX_VALUE, true, new p(i2))).b;
    }

    public final void b() {
        i iVar = this.f10565a;
        try {
            iVar.f10576f.a(new e(this));
        } catch (Throwable th) {
            iVar.f(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005b A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:7:0x0014, B:10:0x0019, B:12:0x001d, B:14:0x002a, B:22:0x004b, B:24:0x0055, B:26:0x0058, B:28:0x005b, B:30:0x006b, B:31:0x006e), top: B:70:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x006b A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:7:0x0014, B:10:0x0019, B:12:0x001d, B:14:0x002a, B:22:0x004b, B:24:0x0055, B:26:0x0058, B:28:0x005b, B:30:0x006b, B:31:0x006e), top: B:70:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    public final CharSequence c(CharSequence charSequence, int i2, int i3, boolean z) throws Throwable {
        z zVar;
        CharSequence charSequence2;
        Throwable th;
        int i4;
        v vVar;
        x[] xVarArr;
        int spanStart;
        org.jose4j.jwa.e eVar = this.b;
        eVar.getClass();
        boolean z2 = charSequence instanceof v;
        if (z2) {
            ((v) charSequence).a();
        }
        if (z2) {
            zVar = new z((Spannable) charSequence);
            if (zVar != null) {
                for (x xVar : xVarArr) {
                    spanStart = zVar.b.getSpanStart(xVar);
                    int spanEnd = zVar.b.getSpanEnd(xVar);
                    if (spanStart != i3) {
                        zVar.removeSpan(xVar);
                    }
                    i2 = Math.min(spanStart, i2);
                    i3 = Math.max(spanEnd, i3);
                }
            }
            i4 = i2;
            if (i4 != i3) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
                vVar = (v) charSequence2;
                vVar.b();
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
                vVar = (v) charSequence2;
                vVar.b();
            }
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    zVar = new z((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((v) charSequence2).b();
                    throw th;
                }
            } else if (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i2 - 1, i3 + 1, x.class) > i3) {
                zVar = null;
            } else {
                zVar = new z();
                zVar.f10608a = false;
                zVar.b = new SpannableString(charSequence);
            }
            if (zVar != null && (xVarArr = (x[]) zVar.b.getSpans(i2, i3, x.class)) != null && xVarArr.length > 0) {
                while (i < r4) {
                    spanStart = zVar.b.getSpanStart(xVar);
                    int spanEnd2 = zVar.b.getSpanEnd(xVar);
                    if (spanStart != i3) {
                        zVar.removeSpan(xVar);
                    }
                    i2 = Math.min(spanStart, i2);
                    i3 = Math.max(spanEnd2, i3);
                }
            }
            i4 = i2;
            if (i4 != i3 || i4 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
                vVar = (v) charSequence2;
            } else {
                try {
                    charSequence2 = charSequence;
                    try {
                        z zVar2 = (z) eVar.D(charSequence2, i4, i3, Integer.MAX_VALUE, z, new com.google.net.cronet.okhttptransport.b(zVar, (com.moengage.core.internal.utils.a) eVar.b));
                        if (zVar2 == null) {
                            if (z2) {
                                vVar = (v) charSequence2;
                            }
                            return charSequence2;
                        }
                        Spannable spannable = zVar2.b;
                        if (z2) {
                            ((v) charSequence2).b();
                        }
                        return spannable;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        if (!z2) {
                            throw th;
                        }
                        ((v) charSequence2).b();
                        throw th;
                    }
                } catch (Throwable th4) {
                    charSequence2 = charSequence;
                    th = th4;
                }
            }
            vVar.b();
            return charSequence2;
        } catch (Throwable th5) {
            th = th5;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th;
        }
        ((v) charSequence2).b();
        throw th;
    }

    public final void d(EditorInfo editorInfo) {
        Bundle bundle = editorInfo.extras;
        androidx.emoji2.text.flatbuffer.b bVar = (androidx.emoji2.text.flatbuffer.b) this.f10566c.b;
        int iA = bVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? bVar.b.getInt(iA + bVar.f10567a) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
