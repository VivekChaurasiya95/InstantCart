package kotlin.text;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\u0018\u0000 \u00132\u00060\u0001j\u0002`\u0002:\u0002\u0014\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lkotlin/text/Regex;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "pattern", "<init>", "(Ljava/lang/String;)V", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "", "replacement", "replace", "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "b", "Serialized", "kotlin/text/o", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Regex implements Serializable {

    @NotNull
    public static final o b = new o(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f87540a;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0002\u0018\u0000 \u00062\u00060\u0001j\u0002`\u0002:\u0001\u0007J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lkotlin/text/Regex$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "readResolve", "()Ljava/lang/Object;", "c", "kotlin/text/p", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Serialized implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final p f87541c = new p(null);
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f87542a;
        public final int b;

        public Serialized(String str, int i2) {
            str.getClass();
            this.f87542a = str;
            this.b = i2;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.f87542a, this.b);
            patternCompile.getClass();
            return new Regex(patternCompile);
        }
    }

    public Regex(String str, Set set) {
        set.getClass();
        o oVar = b;
        Iterator it = set.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= ((RegexOption) it.next()).getValue();
        }
        oVar.getClass();
        Pattern patternCompile = Pattern.compile(str, (value & 2) != 0 ? value | 64 : value);
        patternCompile.getClass();
        this.f87540a = patternCompile;
    }

    public static kotlin.sequences.l c(Regex regex, CharSequence charSequence) {
        regex.getClass();
        charSequence.getClass();
        if (charSequence.length() >= 0) {
            return new kotlin.sequences.l(new androidx.compose.animation.core.d(18, regex, charSequence), Regex$findAll$2.b);
        }
        com.google.gson.internal.c.i(charSequence.length(), defpackage.w.r(0, "Start index out of bounds: ", ", input length: "));
        return null;
    }

    private final void readObject(ObjectInputStream input) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        Pattern pattern = this.f87540a;
        String strPattern = pattern.pattern();
        strPattern.getClass();
        return new Serialized(strPattern, pattern.flags());
    }

    public final boolean a(CharSequence charSequence) {
        charSequence.getClass();
        return this.f87540a.matcher(charSequence).find();
    }

    public final n b(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.f87540a.matcher(charSequence);
        matcher.getClass();
        if (matcher.find(0)) {
            return new n(matcher, charSequence);
        }
        return null;
    }

    public final n d(int i2, String str) {
        str.getClass();
        Matcher matcherRegion = this.f87540a.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i2, str.length());
        if (matcherRegion.lookingAt()) {
            return new n(matcherRegion, str);
        }
        return null;
    }

    public final n e(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.f87540a.matcher(charSequence);
        matcher.getClass();
        if (matcher.matches()) {
            return new n(matcher, charSequence);
        }
        return null;
    }

    public final boolean f(CharSequence charSequence) {
        charSequence.getClass();
        return this.f87540a.matcher(charSequence).matches();
    }

    public final String g(String str, Function1 function1) {
        str.getClass();
        n nVarB = b(str);
        if (nVarB == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, nVarB.b().f87487a);
            sb.append((CharSequence) function1.invoke(nVarB));
            i2 = nVarB.b().b + 1;
            nVarB = nVarB.next();
            if (i2 >= length) {
                break;
            }
        } while (nVarB != null);
        if (i2 < length) {
            sb.append((CharSequence) str, i2, length);
        }
        return sb.toString();
    }

    public final String h(String str, String str2) {
        str.getClass();
        String strReplaceFirst = this.f87540a.matcher(str).replaceFirst(str2);
        strReplaceFirst.getClass();
        return strReplaceFirst;
    }

    public final List i(CharSequence charSequence) {
        charSequence.getClass();
        int iEnd = 0;
        StringsKt__StringsKt.B(0);
        Matcher matcher = this.f87540a.matcher(charSequence);
        if (!matcher.find()) {
            return kotlin.collections.z.c(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    @NotNull
    public final String replace(@NotNull CharSequence input, @NotNull String replacement) {
        input.getClass();
        replacement.getClass();
        String strReplaceAll = this.f87540a.matcher(input).replaceAll(replacement);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final String toString() {
        String string = this.f87540a.toString();
        string.getClass();
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(@NotNull String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this(patternCompile);
    }

    public Regex(String str, RegexOption regexOption) {
        str.getClass();
        regexOption.getClass();
        o oVar = b;
        int value = regexOption.getValue();
        oVar.getClass();
        Pattern patternCompile = Pattern.compile(str, (value & 2) != 0 ? value | 64 : value);
        patternCompile.getClass();
        this.f87540a = patternCompile;
    }

    public Regex(Pattern pattern) {
        pattern.getClass();
        this.f87540a = pattern;
    }
}
