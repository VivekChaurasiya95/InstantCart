package org.bouncycastle.asn1.x9;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89465a;

    public /* synthetic */ d(int i2) {
        this.f89465a = i2;
    }

    @Override // org.bouncycastle.asn1.x9.i
    public final h createParameters() {
        switch (this.f89465a) {
            case 0:
                BigInteger bigIntegerA = e.a("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
                org.bouncycastle.math.ec.g gVar = new org.bouncycastle.math.ec.g(e.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), e.a("fffffffffffffffffffffffffffffffefffffffffffffffc"), e.a("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), bigIntegerA, bigIntegerValueOf);
                return new h(gVar, e.b(gVar, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), bigIntegerA, bigIntegerValueOf, org.bouncycastle.util.encoders.a.c("3045AE6FC8422f64ED579528D38120EAE12196D5"));
            case 1:
                BigInteger bigIntegerA2 = e.a("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                BigInteger bigIntegerValueOf2 = BigInteger.valueOf(65070L);
                org.bouncycastle.math.ec.f fVar = new org.bouncycastle.math.ec.f(304, 1, 2, 11, e.a("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), e.a("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), bigIntegerA2, bigIntegerValueOf2);
                return new h(fVar, e.b(fVar, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), bigIntegerA2, bigIntegerValueOf2, null);
            case 2:
                BigInteger bigIntegerA3 = e.a("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                BigInteger bigIntegerValueOf3 = BigInteger.valueOf(76L);
                org.bouncycastle.math.ec.f fVar2 = new org.bouncycastle.math.ec.f(359, 68, e.a("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), e.a("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), bigIntegerA3, bigIntegerValueOf3);
                return new h(fVar2, e.b(fVar2, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), bigIntegerA3, bigIntegerValueOf3, null);
            case 3:
                BigInteger bigIntegerA4 = e.a("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                BigInteger bigIntegerValueOf4 = BigInteger.valueOf(65392L);
                org.bouncycastle.math.ec.f fVar3 = new org.bouncycastle.math.ec.f(368, 1, 2, 85, e.a("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), e.a("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), bigIntegerA4, bigIntegerValueOf4);
                return new h(fVar3, e.b(fVar3, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), bigIntegerA4, bigIntegerValueOf4, null);
            case 4:
                BigInteger bigIntegerA5 = e.a("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                BigInteger bigIntegerValueOf5 = BigInteger.valueOf(10080L);
                org.bouncycastle.math.ec.f fVar4 = new org.bouncycastle.math.ec.f(431, 120, e.a("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), e.a("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), bigIntegerA5, bigIntegerValueOf5);
                return new h(fVar4, e.b(fVar4, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), bigIntegerA5, bigIntegerValueOf5, null);
            case 5:
                BigInteger bigIntegerA6 = e.a("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                BigInteger bigIntegerValueOf6 = BigInteger.valueOf(1L);
                org.bouncycastle.math.ec.g gVar2 = new org.bouncycastle.math.ec.g(e.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), e.a("fffffffffffffffffffffffffffffffefffffffffffffffc"), e.a("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), bigIntegerA6, bigIntegerValueOf6);
                return new h(gVar2, e.b(gVar2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), bigIntegerA6, bigIntegerValueOf6, org.bouncycastle.util.encoders.a.c("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
            case 6:
                BigInteger bigIntegerA7 = e.a("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                BigInteger bigIntegerValueOf7 = BigInteger.valueOf(1L);
                org.bouncycastle.math.ec.g gVar3 = new org.bouncycastle.math.ec.g(e.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), e.a("fffffffffffffffffffffffffffffffefffffffffffffffc"), e.a("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), bigIntegerA7, bigIntegerValueOf7);
                return new h(gVar3, e.b(gVar3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), bigIntegerA7, bigIntegerValueOf7, org.bouncycastle.util.encoders.a.c("c469684435deb378c4b65ca9591e2a5763059a2e"));
            case 7:
                BigInteger bigIntegerA8 = e.a("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                BigInteger bigIntegerValueOf8 = BigInteger.valueOf(1L);
                org.bouncycastle.math.ec.g gVar4 = new org.bouncycastle.math.ec.g(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), e.a("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), e.a("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), bigIntegerA8, bigIntegerValueOf8);
                return new h(gVar4, e.b(gVar4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), bigIntegerA8, bigIntegerValueOf8, org.bouncycastle.util.encoders.a.c("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
            case 8:
                BigInteger bigIntegerA9 = e.a("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                BigInteger bigIntegerValueOf9 = BigInteger.valueOf(1L);
                org.bouncycastle.math.ec.g gVar5 = new org.bouncycastle.math.ec.g(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), e.a("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), e.a("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), bigIntegerA9, bigIntegerValueOf9);
                return new h(gVar5, e.b(gVar5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), bigIntegerA9, bigIntegerValueOf9, org.bouncycastle.util.encoders.a.c("e8b4011604095303ca3b8099982be09fcb9ae616"));
            case 9:
                BigInteger bigIntegerA10 = e.a("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                BigInteger bigIntegerValueOf10 = BigInteger.valueOf(1L);
                org.bouncycastle.math.ec.g gVar6 = new org.bouncycastle.math.ec.g(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), e.a("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), e.a("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), bigIntegerA10, bigIntegerValueOf10);
                return new h(gVar6, e.b(gVar6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), bigIntegerA10, bigIntegerValueOf10, org.bouncycastle.util.encoders.a.c("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
            case 10:
                BigInteger bigIntegerA11 = e.a("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                BigInteger bigIntegerValueOf11 = BigInteger.valueOf(1L);
                org.bouncycastle.math.ec.g gVar7 = new org.bouncycastle.math.ec.g(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), e.a("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), e.a("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), bigIntegerA11, bigIntegerValueOf11);
                return new h(gVar7, e.b(gVar7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), bigIntegerA11, bigIntegerValueOf11, org.bouncycastle.util.encoders.a.c("c49d360886e704936a6678e1139d26b7819f7e90"));
            case 11:
                BigInteger bigIntegerA12 = e.a("0400000000000000000001E60FC8821CC74DAEAFC1");
                BigInteger bigIntegerValueOf12 = BigInteger.valueOf(2L);
                org.bouncycastle.math.ec.f fVar5 = new org.bouncycastle.math.ec.f(163, 1, 2, 8, e.a("072546B5435234A422E0789675F432C89435DE5242"), e.a("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), bigIntegerA12, bigIntegerValueOf12);
                return new h(fVar5, e.b(fVar5, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), bigIntegerA12, bigIntegerValueOf12, org.bouncycastle.util.encoders.a.c("D2C0FB15760860DEF1EEF4D696E6768756151754"));
            default:
                BigInteger bigIntegerA13 = e.a("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                BigInteger bigIntegerValueOf13 = BigInteger.valueOf(2L);
                org.bouncycastle.math.ec.f fVar6 = new org.bouncycastle.math.ec.f(163, 1, 2, 8, e.a("0108B39E77C4B108BED981ED0E890E117C511CF072"), e.a("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), bigIntegerA13, bigIntegerValueOf13);
                return new h(fVar6, e.b(fVar6, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), bigIntegerA13, bigIntegerValueOf13, null);
        }
    }
}
