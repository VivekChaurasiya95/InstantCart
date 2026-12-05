package okhttp3.internal.publicsuffix;

import com.moengage.core.internal.repository.e;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.net.IDN;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal._UtilCommonKt;
import okio.ByteString;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "publicSuffixList", "Lokhttp3/internal/publicsuffix/PublicSuffixList;", "<init>", "(Lokhttp3/internal/publicsuffix/PublicSuffixList;)V", "getEffectiveTldPlusOne", "", "domain", "splitDomain", "", "findMatchingRule", "domainLabels", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<String> PREVAILING_RULE;

    @NotNull
    private static final ByteString WILDCARD_LABEL;

    @NotNull
    private static PublicSuffixDatabase instance;

    @NotNull
    private final PublicSuffixList publicSuffixList;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\fJ)\u0010\u000e\u001a\u0004\u0018\u00010\b*\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase$Companion;", "", "<init>", "()V", "WILDCARD_LABEL", "Lokio/ByteString;", "PREVAILING_RULE", "", "", "EXCEPTION_MARKER", "", "instance", "Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "get", "binarySearch", "labels", "", "labelIndex", "", "(Lokio/ByteString;[Lokio/ByteString;I)Ljava/lang/String;", "resetForTests", "", "resetForTests$okhttp", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String binarySearch(ByteString byteString, ByteString[] byteStringArr, int i2) {
            int i3;
            int iAnd;
            boolean z;
            int iAnd2;
            int iE = byteString.e();
            int i4 = 0;
            while (i4 < iE) {
                int i5 = (i4 + iE) / 2;
                while (i5 > -1 && byteString.j(i5) != 10) {
                    i5--;
                }
                int i6 = i5 + 1;
                int i7 = 1;
                while (true) {
                    i3 = i6 + i7;
                    if (byteString.j(i3) == 10) {
                        break;
                    }
                    i7++;
                }
                int i8 = i3 - i6;
                int i9 = i2;
                boolean z2 = false;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (z2) {
                        iAnd = 46;
                        z = false;
                    } else {
                        boolean z3 = z2;
                        iAnd = _UtilCommonKt.and(byteStringArr[i9].j(i10), 255);
                        z = z3;
                    }
                    iAnd2 = iAnd - _UtilCommonKt.and(byteString.j(i6 + i11), 255);
                    if (iAnd2 != 0) {
                        break;
                    }
                    i11++;
                    i10++;
                    if (i11 == i8) {
                        break;
                    }
                    if (byteStringArr[i9].e() != i10) {
                        z2 = z;
                    } else {
                        if (i9 == byteStringArr.length - 1) {
                            break;
                        }
                        i9++;
                        z2 = true;
                        i10 = -1;
                    }
                }
                if (iAnd2 >= 0) {
                    if (iAnd2 <= 0) {
                        int i12 = i8 - i11;
                        int iE2 = byteStringArr[i9].e() - i10;
                        int length = byteStringArr.length;
                        for (int i13 = i9 + 1; i13 < length; i13++) {
                            iE2 += byteStringArr[i13].e();
                        }
                        if (iE2 >= i12) {
                            if (iE2 <= i12) {
                                return byteString.p(i6, i8 + i6).o(Charsets.UTF_8);
                            }
                        }
                    }
                    i4 = i3 + 1;
                }
                iE = i5;
            }
            return null;
        }

        @NotNull
        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.instance;
        }

        public final void resetForTests$okhttp() {
            PublicSuffixDatabase.instance = new PublicSuffixDatabase(PublicSuffixList_androidKt.getDefault(PublicSuffixList.INSTANCE));
        }

        private Companion() {
        }
    }

    static {
        ByteString byteString = ByteString.f88811d;
        WILDCARD_LABEL = new ByteString(Arrays.copyOf(new byte[]{42}, 1));
        PREVAILING_RULE = z.c(ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
        instance = new PublicSuffixDatabase(PublicSuffixList_androidKt.getDefault(PublicSuffixList.INSTANCE));
    }

    public PublicSuffixDatabase(@NotNull PublicSuffixList publicSuffixList) {
        publicSuffixList.getClass();
        this.publicSuffixList = publicSuffixList;
    }

    private final List<String> findMatchingRule(List<String> domainLabels) {
        String str;
        String strBinarySearch;
        String strBinarySearch2;
        List<String> listD0;
        List<String> listD1;
        this.publicSuffixList.ensureLoaded();
        int size = domainLabels.size();
        ByteString[] byteStringArr = new ByteString[size];
        for (int i2 = 0; i2 < size; i2++) {
            ByteString byteString = ByteString.f88811d;
            byteStringArr[i2] = e.d(domainLabels.get(i2));
        }
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= size) {
                strBinarySearch = null;
                break;
            }
            strBinarySearch = INSTANCE.binarySearch(this.publicSuffixList.getBytes(), byteStringArr, i3);
            if (strBinarySearch != null) {
                break;
            }
            i3++;
        }
        if (size <= 1) {
            strBinarySearch2 = null;
            break;
        }
        ByteString[] byteStringArr2 = (ByteString[]) byteStringArr.clone();
        int length = byteStringArr2.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                strBinarySearch2 = null;
                break;
            }
            byteStringArr2[i4] = WILDCARD_LABEL;
            strBinarySearch2 = INSTANCE.binarySearch(this.publicSuffixList.getBytes(), byteStringArr2, i4);
            if (strBinarySearch2 != null) {
                break;
            }
            i4++;
        }
        if (strBinarySearch2 != null) {
            int i5 = size - 1;
            for (int i6 = 0; i6 < i5; i6++) {
                String strBinarySearch3 = INSTANCE.binarySearch(this.publicSuffixList.getExceptionBytes(), byteStringArr, i6);
                if (strBinarySearch3 != null) {
                    str = strBinarySearch3;
                    break;
                }
            }
        }
        if (str != null) {
            return StringsKt.d0("!".concat(str), new char[]{FilenameUtils.EXTENSION_SEPARATOR});
        }
        if (strBinarySearch == null && strBinarySearch2 == null) {
            return PREVAILING_RULE;
        }
        if (strBinarySearch == null || (listD0 = StringsKt.d0(strBinarySearch, new char[]{FilenameUtils.EXTENSION_SEPARATOR})) == null) {
            listD0 = EmptyList.f87280a;
        }
        if (strBinarySearch2 == null || (listD1 = StringsKt.d0(strBinarySearch2, new char[]{FilenameUtils.EXTENSION_SEPARATOR})) == null) {
            listD1 = EmptyList.f87280a;
        }
        return listD0.size() > listD1.size() ? listD0 : listD1;
    }

    private final List<String> splitDomain(String domain) {
        List<String> listD0 = StringsKt.d0(domain, new char[]{FilenameUtils.EXTENSION_SEPARATOR});
        return Intrinsics.e(CollectionsKt.c0(listD0), "") ? CollectionsKt.Q(listD0) : listD0;
    }

    public final String getEffectiveTldPlusOne(@NotNull String domain) {
        int size;
        int size2;
        domain.getClass();
        String unicode = IDN.toUnicode(domain);
        unicode.getClass();
        List<String> listSplitDomain = splitDomain(unicode);
        List<String> listFindMatchingRule = findMatchingRule(listSplitDomain);
        if (listSplitDomain.size() == listFindMatchingRule.size() && listFindMatchingRule.get(0).charAt(0) != '!') {
            return null;
        }
        if (listFindMatchingRule.get(0).charAt(0) == '!') {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size();
        } else {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size() + 1;
        }
        return s.k(s.d(CollectionsKt.L(splitDomain(domain)), size - size2), CLConstants.DOT_SALT_DELIMETER);
    }
}
