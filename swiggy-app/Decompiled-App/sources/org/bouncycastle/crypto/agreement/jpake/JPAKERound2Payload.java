package org.bouncycastle.crypto.agreement.jpake;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class JPAKERound2Payload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BigInteger f89485a;
    private final BigInteger[] knowledgeProofForX2s;
    private final String participantId;

    public JPAKERound2Payload(String str, BigInteger bigInteger, BigInteger[] bigIntegerArr) {
        JPAKEUtil.validateNotNull(str, "participantId");
        JPAKEUtil.validateNotNull(bigInteger, "a");
        JPAKEUtil.validateNotNull(bigIntegerArr, "knowledgeProofForX2s");
        this.participantId = str;
        this.f89485a = bigInteger;
        this.knowledgeProofForX2s = n.o(bigIntegerArr, bigIntegerArr.length);
    }

    public BigInteger getA() {
        return this.f89485a;
    }

    public BigInteger[] getKnowledgeProofForX2s() {
        BigInteger[] bigIntegerArr = this.knowledgeProofForX2s;
        return n.o(bigIntegerArr, bigIntegerArr.length);
    }

    public String getParticipantId() {
        return this.participantId;
    }
}
