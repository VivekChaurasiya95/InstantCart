package androidx.activity.result;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import com.swiggy.android.dw.expression.TokenType;
import com.swiggy.android.dw.expression.w;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f214a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f216d;

    public i(CharSequence charSequence, int i2, Locale locale) {
        this.f215c = charSequence;
        if (charSequence.length() < 0) {
            androidx.compose.ui.text.internal.a.a("input start index is outside the CharSequence");
        }
        if (i2 < 0 || i2 > charSequence.length()) {
            androidx.compose.ui.text.internal.a.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f216d = wordInstance;
        this.f214a = Math.max(0, -50);
        this.b = Math.min(charSequence.length(), i2 + 50);
        wordInstance.setText(new androidx.compose.ui.text.android.c(charSequence, i2));
    }

    public static void b(i iVar, TokenType tokenType) {
        ((ArrayList) iVar.f216d).add(new w(tokenType, ((String) iVar.f215c).substring(iVar.f214a, iVar.b), iVar.f214a, null));
    }

    public void A(TextDirectionHeuristic textDirectionHeuristic) {
        this.f216d = textDirectionHeuristic;
    }

    public synchronized void a(long j2, Object obj) {
        int i2 = this.b;
        if (i2 > 0) {
            if (j2 <= ((long[]) this.f215c)[((this.f214a + i2) - 1) % ((Object[]) this.f216d).length]) {
                g();
            }
        }
        h();
        int i3 = this.f214a;
        int i4 = this.b;
        Object[] objArr = (Object[]) this.f216d;
        int length = (i3 + i4) % objArr.length;
        ((long[]) this.f215c)[length] = j2;
        objArr[length] = obj;
        this.b = i4 + 1;
    }

    public char c() {
        String str = (String) this.f215c;
        int i2 = this.b;
        this.b = i2 + 1;
        return str.charAt(i2);
    }

    public IntentSenderRequest d() {
        return new IntentSenderRequest((IntentSender) this.f215c, (Intent) this.f216d, this.f214a, this.b);
    }

    public androidx.core.text.c e() {
        return new androidx.core.text.c((TextPaint) this.f215c, (TextDirectionHeuristic) this.f216d, this.f214a, this.b);
    }

    public void f(int i2) {
        int i3 = this.f214a;
        int i4 = this.b;
        boolean z = false;
        if (i2 <= i4 && i3 <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbU = defpackage.w.u("Invalid offset: ", ". Valid range is [", i2, i3, " , ");
        sbU.append(i4);
        sbU.append(']');
        androidx.compose.ui.text.internal.a.a(sbU.toString());
    }

    public synchronized void g() {
        this.f214a = 0;
        this.b = 0;
        Arrays.fill((Object[]) this.f216d, (Object) null);
    }

    public void h() {
        int length = ((Object[]) this.f216d).length;
        if (this.b < length) {
            return;
        }
        int i2 = length * 2;
        long[] jArr = new long[i2];
        Object[] objArr = new Object[i2];
        int i3 = this.f214a;
        int i4 = length - i3;
        System.arraycopy((long[]) this.f215c, i3, jArr, 0, i4);
        System.arraycopy((Object[]) this.f216d, this.f214a, objArr, 0, i4);
        int i5 = this.f214a;
        if (i5 > 0) {
            System.arraycopy((long[]) this.f215c, 0, jArr, i4, i5);
            System.arraycopy((Object[]) this.f216d, 0, objArr, i4, this.f214a);
        }
        this.f215c = jArr;
        this.f216d = objArr;
        this.f214a = 0;
    }

    public boolean i(int i2) {
        CharSequence charSequence = (CharSequence) this.f215c;
        int i3 = this.f214a + 1;
        if (i2 > this.b || i3 > i2) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i2))) {
            int i4 = i2 - 1;
            if (!Character.isSurrogate(charSequence.charAt(i4))) {
                if (!androidx.emoji2.text.i.d()) {
                    return false;
                }
                androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
                if (iVarA.c() != 1 || iVarA.b(i4, charSequence) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean j(int i2) {
        int i3 = this.f214a + 1;
        if (i2 > this.b || i3 > i2) {
            return false;
        }
        return in.swiggy.android.widget.rxcards.viewmodels.rig.h.z(Character.codePointBefore((CharSequence) this.f215c, i2));
    }

    public boolean k() {
        return this.b >= ((String) this.f215c).length();
    }

    public boolean l(int i2) {
        f(i2);
        if (!((BreakIterator) this.f216d).isBoundary(i2)) {
            return false;
        }
        if (n(i2) && n(i2 - 1) && n(i2 + 1)) {
            return false;
        }
        return i2 <= 0 || i2 >= ((CharSequence) this.f215c).length() - 1 || !(m(i2) || m(i2 + 1));
    }

    public boolean m(int i2) {
        CharSequence charSequence = (CharSequence) this.f215c;
        int i3 = i2 - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i3));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (Intrinsics.e(unicodeBlockOf, unicodeBlock) && Intrinsics.e(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return Intrinsics.e(Character.UnicodeBlock.of(charSequence.charAt(i2)), unicodeBlock) && Intrinsics.e(Character.UnicodeBlock.of(charSequence.charAt(i3)), Character.UnicodeBlock.KATAKANA);
    }

    public boolean n(int i2) {
        CharSequence charSequence = (CharSequence) this.f215c;
        int i3 = this.f214a;
        if (i2 >= this.b || i3 > i2) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i2)) && !Character.isSurrogate(charSequence.charAt(i2))) {
            if (!androidx.emoji2.text.i.d()) {
                return false;
            }
            androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
            if (iVarA.c() != 1 || iVarA.b(i2, charSequence) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean o(int i2) {
        int i3 = this.f214a;
        if (i2 >= this.b || i3 > i2) {
            return false;
        }
        return in.swiggy.android.widget.rxcards.viewmodels.rig.h.z(Character.codePointAt((CharSequence) this.f215c, i2));
    }

    public boolean p(char c2) {
        if (k() || ((String) this.f215c).charAt(this.b) != c2) {
            return false;
        }
        this.b++;
        return true;
    }

    public int q(int i2) {
        f(i2);
        int iFollowing = ((BreakIterator) this.f216d).following(i2);
        return (n(iFollowing + (-1)) && n(iFollowing) && !m(iFollowing)) ? q(iFollowing) : iFollowing;
    }

    public char r() {
        String str = (String) this.f215c;
        int i2 = this.b;
        if (i2 < 0 || i2 >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i2);
    }

    public Object s(long j2, boolean z) {
        Object objT = null;
        long j3 = Long.MAX_VALUE;
        while (this.b > 0) {
            long j4 = j2 - ((long[]) this.f215c)[this.f214a];
            if (j4 < 0 && (z || (-j4) >= j3)) {
                break;
            }
            objT = t();
            j3 = j4;
        }
        return objT;
    }

    public Object t() {
        com.google.android.exoplayer2.util.c.i(this.b > 0);
        Object[] objArr = (Object[]) this.f216d;
        int i2 = this.f214a;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f214a = (i2 + 1) % objArr.length;
        this.b--;
        return obj;
    }

    public int u(int i2) {
        f(i2);
        int iPreceding = ((BreakIterator) this.f216d).preceding(i2);
        return (n(iPreceding) && i(iPreceding) && !m(iPreceding)) ? u(iPreceding) : iPreceding;
    }

    public void v(char c2, TokenType tokenType) {
        if (p(c2)) {
            b(this, tokenType);
            return;
        }
        throw new IllegalArgumentException(("Expected '" + c2 + "' at position " + this.b).toString());
    }

    public void w(int i2) {
        this.f214a = i2;
    }

    public void x(Intent intent) {
        this.f216d = intent;
    }

    public void y(int i2, int i3) {
        this.b = i2;
        this.f214a = i3;
    }

    public void z(int i2) {
        this.b = i2;
    }

    public i() {
        this.f215c = new long[10];
        this.f216d = new Object[10];
    }

    public i(IntentSender intentSender) {
        intentSender.getClass();
        this.f215c = intentSender;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        IntentSender intentSender = pendingIntent.getIntentSender();
        intentSender.getClass();
        this(intentSender);
    }

    public i(TextPaint textPaint) {
        this.f215c = textPaint;
        this.f214a = 1;
        this.b = 1;
        this.f216d = TextDirectionHeuristics.FIRSTSTRONG_LTR;
    }

    public i(int i2, int i3, float[] fArr, float[] fArr2) {
        this.f214a = i2;
        com.google.android.exoplayer2.util.c.e(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.f215c = fArr;
        this.f216d = fArr2;
        this.b = i3;
    }
}
