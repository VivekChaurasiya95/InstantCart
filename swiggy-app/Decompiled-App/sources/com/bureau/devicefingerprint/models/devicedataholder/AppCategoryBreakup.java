package com.bureau.devicefingerprint.models.devicedataholder;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\bG\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bá\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0096\u0002\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020K2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020\u0003HÖ\u0001J\t\u0010M\u001a\u00020NHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001e\u0010\u001bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u001bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b \u0010\u001bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b!\u0010\u001bR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\"\u0010\u001bR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b#\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b$\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b%\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b&\u0010\u001bR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b'\u0010\u001bR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b(\u0010\u001bR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b)\u0010\u001bR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b*\u0010\u001bR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b+\u0010\u001bR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b,\u0010\u001bR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b-\u0010\u001bR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b.\u0010\u001bR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b/\u0010\u001bR\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b0\u0010\u001bR\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b1\u0010\u001b¨\u0006O"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/AppCategoryBreakup;", "", "autoClicker", "", "banking", "betting", "dating", "digitalPayment", "ecommerce", "food", "gaming", "learning", "lending", "neoBank", "news", "other", "ott", "remittance", "socialMedia", "suspicious", "travel", "unknown", "utility", "wealth", Destination.CUSTOMER_WORK, "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAutoClicker", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBanking", "getBetting", "getDating", "getDigitalPayment", "getEcommerce", "getFood", "getGaming", "getLearning", "getLending", "getNeoBank", "getNews", "getOther", "getOtt", "getRemittance", "getSocialMedia", "getSuspicious", "getTravel", "getUnknown", "getUtility", "getWealth", "getWork", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/bureau/devicefingerprint/models/devicedataholder/AppCategoryBreakup;", "equals", "", "hashCode", "toString", "", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AppCategoryBreakup {
    private final Integer autoClicker;
    private final Integer banking;
    private final Integer betting;
    private final Integer dating;
    private final Integer digitalPayment;
    private final Integer ecommerce;
    private final Integer food;
    private final Integer gaming;
    private final Integer learning;
    private final Integer lending;
    private final Integer neoBank;
    private final Integer news;
    private final Integer other;
    private final Integer ott;
    private final Integer remittance;
    private final Integer socialMedia;
    private final Integer suspicious;
    private final Integer travel;
    private final Integer unknown;
    private final Integer utility;
    private final Integer wealth;
    private final Integer work;

    public AppCategoryBreakup(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Integer num16, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, Integer num22) {
        this.autoClicker = num;
        this.banking = num2;
        this.betting = num3;
        this.dating = num4;
        this.digitalPayment = num5;
        this.ecommerce = num6;
        this.food = num7;
        this.gaming = num8;
        this.learning = num9;
        this.lending = num10;
        this.neoBank = num11;
        this.news = num12;
        this.other = num13;
        this.ott = num14;
        this.remittance = num15;
        this.socialMedia = num16;
        this.suspicious = num17;
        this.travel = num18;
        this.unknown = num19;
        this.utility = num20;
        this.wealth = num21;
        this.work = num22;
    }

    public static /* synthetic */ AppCategoryBreakup copy$default(AppCategoryBreakup appCategoryBreakup, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Integer num16, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, Integer num22, int i2, Object obj) {
        Integer num23;
        Integer num24;
        Integer num25 = (i2 & 1) != 0 ? appCategoryBreakup.autoClicker : num;
        Integer num26 = (i2 & 2) != 0 ? appCategoryBreakup.banking : num2;
        Integer num27 = (i2 & 4) != 0 ? appCategoryBreakup.betting : num3;
        Integer num28 = (i2 & 8) != 0 ? appCategoryBreakup.dating : num4;
        Integer num29 = (i2 & 16) != 0 ? appCategoryBreakup.digitalPayment : num5;
        Integer num30 = (i2 & 32) != 0 ? appCategoryBreakup.ecommerce : num6;
        Integer num31 = (i2 & 64) != 0 ? appCategoryBreakup.food : num7;
        Integer num32 = (i2 & 128) != 0 ? appCategoryBreakup.gaming : num8;
        Integer num33 = (i2 & 256) != 0 ? appCategoryBreakup.learning : num9;
        Integer num34 = (i2 & 512) != 0 ? appCategoryBreakup.lending : num10;
        Integer num35 = (i2 & 1024) != 0 ? appCategoryBreakup.neoBank : num11;
        Integer num36 = (i2 & Barcode.FORMAT_PDF417) != 0 ? appCategoryBreakup.news : num12;
        Integer num37 = (i2 & 4096) != 0 ? appCategoryBreakup.other : num13;
        Integer num38 = (i2 & 8192) != 0 ? appCategoryBreakup.ott : num14;
        Integer num39 = num25;
        Integer num40 = (i2 & 16384) != 0 ? appCategoryBreakup.remittance : num15;
        Integer num41 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? appCategoryBreakup.socialMedia : num16;
        Integer num42 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? appCategoryBreakup.suspicious : num17;
        Integer num43 = (i2 & 131072) != 0 ? appCategoryBreakup.travel : num18;
        Integer num44 = (i2 & 262144) != 0 ? appCategoryBreakup.unknown : num19;
        Integer num45 = (i2 & 524288) != 0 ? appCategoryBreakup.utility : num20;
        Integer num46 = (i2 & 1048576) != 0 ? appCategoryBreakup.wealth : num21;
        if ((i2 & 2097152) != 0) {
            num24 = num46;
            num23 = appCategoryBreakup.work;
        } else {
            num23 = num22;
            num24 = num46;
        }
        return appCategoryBreakup.copy(num39, num26, num27, num28, num29, num30, num31, num32, num33, num34, num35, num36, num37, num38, num40, num41, num42, num43, num44, num45, num24, num23);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAutoClicker() {
        return this.autoClicker;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getLending() {
        return this.lending;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getNeoBank() {
        return this.neoBank;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getNews() {
        return this.news;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getOther() {
        return this.other;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getOtt() {
        return this.ott;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getRemittance() {
        return this.remittance;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getSocialMedia() {
        return this.socialMedia;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getSuspicious() {
        return this.suspicious;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getTravel() {
        return this.travel;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getUnknown() {
        return this.unknown;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getBanking() {
        return this.banking;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getUtility() {
        return this.utility;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getWealth() {
        return this.wealth;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getWork() {
        return this.work;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getBetting() {
        return this.betting;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDating() {
        return this.dating;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getDigitalPayment() {
        return this.digitalPayment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getEcommerce() {
        return this.ecommerce;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getFood() {
        return this.food;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getGaming() {
        return this.gaming;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getLearning() {
        return this.learning;
    }

    @NotNull
    public final AppCategoryBreakup copy(Integer autoClicker, Integer banking, Integer betting, Integer dating, Integer digitalPayment, Integer ecommerce, Integer food, Integer gaming, Integer learning, Integer lending, Integer neoBank, Integer news, Integer other, Integer ott, Integer remittance, Integer socialMedia, Integer suspicious, Integer travel, Integer unknown, Integer utility, Integer wealth, Integer work) {
        return new AppCategoryBreakup(autoClicker, banking, betting, dating, digitalPayment, ecommerce, food, gaming, learning, lending, neoBank, news, other, ott, remittance, socialMedia, suspicious, travel, unknown, utility, wealth, work);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppCategoryBreakup)) {
            return false;
        }
        AppCategoryBreakup appCategoryBreakup = (AppCategoryBreakup) other;
        return Intrinsics.e(this.autoClicker, appCategoryBreakup.autoClicker) && Intrinsics.e(this.banking, appCategoryBreakup.banking) && Intrinsics.e(this.betting, appCategoryBreakup.betting) && Intrinsics.e(this.dating, appCategoryBreakup.dating) && Intrinsics.e(this.digitalPayment, appCategoryBreakup.digitalPayment) && Intrinsics.e(this.ecommerce, appCategoryBreakup.ecommerce) && Intrinsics.e(this.food, appCategoryBreakup.food) && Intrinsics.e(this.gaming, appCategoryBreakup.gaming) && Intrinsics.e(this.learning, appCategoryBreakup.learning) && Intrinsics.e(this.lending, appCategoryBreakup.lending) && Intrinsics.e(this.neoBank, appCategoryBreakup.neoBank) && Intrinsics.e(this.news, appCategoryBreakup.news) && Intrinsics.e(this.other, appCategoryBreakup.other) && Intrinsics.e(this.ott, appCategoryBreakup.ott) && Intrinsics.e(this.remittance, appCategoryBreakup.remittance) && Intrinsics.e(this.socialMedia, appCategoryBreakup.socialMedia) && Intrinsics.e(this.suspicious, appCategoryBreakup.suspicious) && Intrinsics.e(this.travel, appCategoryBreakup.travel) && Intrinsics.e(this.unknown, appCategoryBreakup.unknown) && Intrinsics.e(this.utility, appCategoryBreakup.utility) && Intrinsics.e(this.wealth, appCategoryBreakup.wealth) && Intrinsics.e(this.work, appCategoryBreakup.work);
    }

    public final Integer getAutoClicker() {
        return this.autoClicker;
    }

    public final Integer getBanking() {
        return this.banking;
    }

    public final Integer getBetting() {
        return this.betting;
    }

    public final Integer getDating() {
        return this.dating;
    }

    public final Integer getDigitalPayment() {
        return this.digitalPayment;
    }

    public final Integer getEcommerce() {
        return this.ecommerce;
    }

    public final Integer getFood() {
        return this.food;
    }

    public final Integer getGaming() {
        return this.gaming;
    }

    public final Integer getLearning() {
        return this.learning;
    }

    public final Integer getLending() {
        return this.lending;
    }

    public final Integer getNeoBank() {
        return this.neoBank;
    }

    public final Integer getNews() {
        return this.news;
    }

    public final Integer getOther() {
        return this.other;
    }

    public final Integer getOtt() {
        return this.ott;
    }

    public final Integer getRemittance() {
        return this.remittance;
    }

    public final Integer getSocialMedia() {
        return this.socialMedia;
    }

    public final Integer getSuspicious() {
        return this.suspicious;
    }

    public final Integer getTravel() {
        return this.travel;
    }

    public final Integer getUnknown() {
        return this.unknown;
    }

    public final Integer getUtility() {
        return this.utility;
    }

    public final Integer getWealth() {
        return this.wealth;
    }

    public final Integer getWork() {
        return this.work;
    }

    public int hashCode() {
        Integer num = this.autoClicker;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.banking;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.betting;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.dating;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.digitalPayment;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.ecommerce;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.food;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.gaming;
        int iHashCode8 = (iHashCode7 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.learning;
        int iHashCode9 = (iHashCode8 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.lending;
        int iHashCode10 = (iHashCode9 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.neoBank;
        int iHashCode11 = (iHashCode10 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.news;
        int iHashCode12 = (iHashCode11 + (num12 == null ? 0 : num12.hashCode())) * 31;
        Integer num13 = this.other;
        int iHashCode13 = (iHashCode12 + (num13 == null ? 0 : num13.hashCode())) * 31;
        Integer num14 = this.ott;
        int iHashCode14 = (iHashCode13 + (num14 == null ? 0 : num14.hashCode())) * 31;
        Integer num15 = this.remittance;
        int iHashCode15 = (iHashCode14 + (num15 == null ? 0 : num15.hashCode())) * 31;
        Integer num16 = this.socialMedia;
        int iHashCode16 = (iHashCode15 + (num16 == null ? 0 : num16.hashCode())) * 31;
        Integer num17 = this.suspicious;
        int iHashCode17 = (iHashCode16 + (num17 == null ? 0 : num17.hashCode())) * 31;
        Integer num18 = this.travel;
        int iHashCode18 = (iHashCode17 + (num18 == null ? 0 : num18.hashCode())) * 31;
        Integer num19 = this.unknown;
        int iHashCode19 = (iHashCode18 + (num19 == null ? 0 : num19.hashCode())) * 31;
        Integer num20 = this.utility;
        int iHashCode20 = (iHashCode19 + (num20 == null ? 0 : num20.hashCode())) * 31;
        Integer num21 = this.wealth;
        int iHashCode21 = (iHashCode20 + (num21 == null ? 0 : num21.hashCode())) * 31;
        Integer num22 = this.work;
        return iHashCode21 + (num22 != null ? num22.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Integer num = this.autoClicker;
        Integer num2 = this.banking;
        Integer num3 = this.betting;
        Integer num4 = this.dating;
        Integer num5 = this.digitalPayment;
        Integer num6 = this.ecommerce;
        Integer num7 = this.food;
        Integer num8 = this.gaming;
        Integer num9 = this.learning;
        Integer num10 = this.lending;
        Integer num11 = this.neoBank;
        Integer num12 = this.news;
        Integer num13 = this.other;
        Integer num14 = this.ott;
        Integer num15 = this.remittance;
        Integer num16 = this.socialMedia;
        Integer num17 = this.suspicious;
        Integer num18 = this.travel;
        Integer num19 = this.unknown;
        Integer num20 = this.utility;
        Integer num21 = this.wealth;
        Integer num22 = this.work;
        StringBuilder sb = new StringBuilder("AppCategoryBreakup(autoClicker=");
        sb.append(num);
        sb.append(", banking=");
        sb.append(num2);
        sb.append(", betting=");
        a1.A(sb, num3, ", dating=", num4, ", digitalPayment=");
        a1.A(sb, num5, ", ecommerce=", num6, ", food=");
        a1.A(sb, num7, ", gaming=", num8, ", learning=");
        a1.A(sb, num9, ", lending=", num10, ", neoBank=");
        a1.A(sb, num11, ", news=", num12, ", other=");
        a1.A(sb, num13, ", ott=", num14, ", remittance=");
        a1.A(sb, num15, ", socialMedia=", num16, ", suspicious=");
        a1.A(sb, num17, ", travel=", num18, ", unknown=");
        a1.A(sb, num19, ", utility=", num20, ", wealth=");
        sb.append(num21);
        sb.append(", work=");
        sb.append(num22);
        sb.append(")");
        return sb.toString();
    }
}
