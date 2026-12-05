package kotlin.text;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.collections.u0;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements MatchResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f87564a;
    public final CharSequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f87565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u0 f87566d;

    public n(Matcher matcher, CharSequence charSequence) {
        matcher.getClass();
        charSequence.getClass();
        this.f87564a = matcher;
        this.b = charSequence;
        this.f87565c = new m(this);
    }

    @Override // kotlin.text.MatchResult
    public final List a() {
        if (this.f87566d == null) {
            this.f87566d = new u0(this);
        }
        u0 u0Var = this.f87566d;
        u0Var.getClass();
        return u0Var;
    }

    @Override // kotlin.text.MatchResult
    public final IntRange b() {
        Matcher matcher = this.f87564a;
        return kotlin.ranges.r.k(matcher.start(), matcher.end());
    }

    @Override // kotlin.text.MatchResult
    public final String getValue() {
        String strGroup = this.f87564a.group();
        strGroup.getClass();
        return strGroup;
    }

    @Override // kotlin.text.MatchResult
    public final n next() {
        Matcher matcher = this.f87564a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        if (matcher2.find(iEnd)) {
            return new n(matcher2, charSequence);
        }
        return null;
    }
}
