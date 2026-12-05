package org.bouncycastle.asn1.sec;

import com.google.mlkit.genai.common.GenAiException;
import java.math.BigInteger;
import org.bouncycastle.asn1.x9.e;
import org.bouncycastle.asn1.x9.h;
import org.bouncycastle.asn1.x9.i;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89396a;

    public /* synthetic */ b(int i2) {
        this.f89396a = i2;
    }

    @Override // org.bouncycastle.asn1.x9.i
    public final h createParameters() {
        switch (this.f89396a) {
            case 0:
                BigInteger bigIntegerA = c.a("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF");
                BigInteger bigIntegerA2 = c.a("D6031998D1B3BBFEBF59CC9BBFF9AEE1");
                BigInteger bigIntegerA3 = c.a("5EEEFCA380D02919DC2C6558BB6D8A5D");
                byte[] bArrC = org.bouncycastle.util.encoders.a.c("004D696E67687561517512D8F03431FCE63B88F4");
                BigInteger bigIntegerA4 = c.a("3FFFFFFF7FFFFFFFBE0024720613B5A3");
                BigInteger bigIntegerValueOf = BigInteger.valueOf(4L);
                g gVar = new g(bigIntegerA, bigIntegerA2, bigIntegerA3, bigIntegerA4, bigIntegerValueOf);
                return new h(gVar, c.b(gVar, "047B6AA5D85E572983E6FB32A7CDEBC14027B6916A894D3AEE7106FE805FC34B44"), bigIntegerA4, bigIntegerValueOf, bArrC);
            case 1:
                BigInteger bigIntegerA5 = c.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73");
                BigInteger bigInteger = org.bouncycastle.math.ec.a.f89546a;
                BigInteger bigIntegerValueOf2 = BigInteger.valueOf(7L);
                BigInteger bigIntegerA6 = c.a("0100000000000000000001B8FA16DFAB9ACA16B6B3");
                BigInteger bigIntegerValueOf3 = BigInteger.valueOf(1L);
                BigInteger bigInteger2 = new BigInteger("9ba48cba5ebcb9b6bd33b92830b2a2e0e192f10a", 16);
                new BigInteger("c39c6c3b3a36d7701b9c71a1f5804ae5d0003f4", 16);
                org.bouncycastle.math.ec.h hVarC = c.c(new g(bigIntegerA5, bigInteger, bigIntegerValueOf2, bigIntegerA6, bigIntegerValueOf3), new org.bouncycastle.math.ec.endo.c(bigInteger2, new in.swiggy.android.widget.instamart.item.component.carousel.c(new BigInteger[]{new BigInteger("9162fbe73984472a0a9e", 16), new BigInteger("-96341f1138933bc2f505", 16)}, new BigInteger[]{new BigInteger("127971af8721782ecffa3", 16), new BigInteger("9162fbe73984472a0a9e", 16)}, new BigInteger("9162fbe73984472a0a9d0590", 16), new BigInteger("96341f1138933bc2f503fd44", 16), 176)));
                return new h(hVarC, c.b(hVarC, "043B4C382CE37AA192A4019E763036F4F5DD4D7EBB938CF935318FDCED6BC28286531733C3F03C4FEE"), bigIntegerA6, bigIntegerValueOf3, null);
            case 2:
                BigInteger bigIntegerA7 = c.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF");
                BigInteger bigIntegerA8 = c.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC");
                BigInteger bigIntegerA9 = c.a("1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45");
                byte[] bArrC2 = org.bouncycastle.util.encoders.a.c("1053CDE42C14D696E67687561517533BF3F83345");
                BigInteger bigIntegerA10 = c.a("0100000000000000000001F4C8F927AED3CA752257");
                BigInteger bigIntegerValueOf4 = BigInteger.valueOf(1L);
                g gVar2 = new g(bigIntegerA7, bigIntegerA8, bigIntegerA9, bigIntegerA10, bigIntegerValueOf4);
                return new h(gVar2, c.b(gVar2, "044A96B5688EF573284664698968C38BB913CBFC8223A628553168947D59DCC912042351377AC5FB32"), bigIntegerA10, bigIntegerValueOf4, bArrC2);
            case 3:
                BigInteger bigIntegerA11 = c.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73");
                BigInteger bigIntegerA12 = c.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70");
                BigInteger bigIntegerA13 = c.a("B4E134D3FB59EB8BAB57274904664D5AF50388BA");
                byte[] bArrC3 = org.bouncycastle.util.encoders.a.c("B99B99B099B323E02709A4D696E6768756151751");
                BigInteger bigIntegerA14 = c.a("0100000000000000000000351EE786A818F3A1A16B");
                BigInteger bigIntegerValueOf5 = BigInteger.valueOf(1L);
                g gVar3 = new g(bigIntegerA11, bigIntegerA12, bigIntegerA13, bigIntegerA14, bigIntegerValueOf5);
                return new h(gVar3, c.b(gVar3, "0452DCB034293A117E1F4FF11B30F7199D3144CE6DFEAFFEF2E331F296E071FA0DF9982CFEA7D43F2E"), bigIntegerA14, bigIntegerValueOf5, bArrC3);
            case 4:
                BigInteger bigIntegerA15 = c.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37");
                BigInteger bigInteger3 = org.bouncycastle.math.ec.a.f89546a;
                BigInteger bigIntegerValueOf6 = BigInteger.valueOf(3L);
                BigInteger bigIntegerA16 = c.a("FFFFFFFFFFFFFFFFFFFFFFFE26F2FC170F69466A74DEFD8D");
                BigInteger bigIntegerValueOf7 = BigInteger.valueOf(1L);
                BigInteger bigInteger4 = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                org.bouncycastle.math.ec.h hVarC2 = c.c(new g(bigIntegerA15, bigInteger3, bigIntegerValueOf6, bigIntegerA16, bigIntegerValueOf7), new org.bouncycastle.math.ec.endo.c(bigInteger4, new in.swiggy.android.widget.instamart.item.component.carousel.c(new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208)));
                return new h(hVarC2, c.b(hVarC2, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), bigIntegerA16, bigIntegerValueOf7, null);
            case 5:
                BigInteger bigIntegerA17 = c.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF");
                BigInteger bigIntegerA18 = c.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC");
                BigInteger bigIntegerA19 = c.a("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1");
                byte[] bArrC4 = org.bouncycastle.util.encoders.a.c("3045AE6FC8422F64ED579528D38120EAE12196D5");
                BigInteger bigIntegerA20 = c.a("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831");
                BigInteger bigIntegerValueOf8 = BigInteger.valueOf(1L);
                g gVar4 = new g(bigIntegerA17, bigIntegerA18, bigIntegerA19, bigIntegerA20, bigIntegerValueOf8);
                return new h(gVar4, c.b(gVar4, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), bigIntegerA20, bigIntegerValueOf8, bArrC4);
            case 6:
                BigInteger bigIntegerA21 = org.bouncycastle.asn1.teletrust.a.a("D35E472036BC4FB7E13C785ED201E065F98FCFA5B68F12A32D482EC7EE8658E98691555B44C59311");
                BigInteger bigIntegerValueOf9 = BigInteger.valueOf(1L);
                g gVar5 = new g(org.bouncycastle.asn1.teletrust.a.a("D35E472036BC4FB7E13C785ED201E065F98FCFA6F6F40DEF4F92B9EC7893EC28FCD412B1F1B32E27"), org.bouncycastle.asn1.teletrust.a.a("D35E472036BC4FB7E13C785ED201E065F98FCFA6F6F40DEF4F92B9EC7893EC28FCD412B1F1B32E24"), org.bouncycastle.asn1.teletrust.a.a("A7F561E038EB1ED560B3D147DB782013064C19F27ED27C6780AAF77FB8A547CEB5B4FEF422340353"), bigIntegerA21, bigIntegerValueOf9);
                return new h(gVar5, org.bouncycastle.asn1.teletrust.a.b(gVar5, "04925BE9FB01AFC6FB4D3E7D4990010F813408AB106C4F09CB7EE07868CC136FFF3357F624A21BED5263BA3A7A27483EBF6671DBEF7ABB30EBEE084E58A0B077AD42A5A0989D1EE71B1B9BC0455FB0D2C3"), bigIntegerA21, bigIntegerValueOf9, null);
            case 7:
                BigInteger bigIntegerA22 = org.bouncycastle.asn1.teletrust.a.a("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B31F166E6CAC0425A7CF3AB6AF6B7FC3103B883202E9046565");
                BigInteger bigIntegerValueOf10 = BigInteger.valueOf(1L);
                g gVar6 = new g(org.bouncycastle.asn1.teletrust.a.a("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B412B1DA197FB71123ACD3A729901D1A71874700133107EC53"), org.bouncycastle.asn1.teletrust.a.a("7BC382C63D8C150C3C72080ACE05AFA0C2BEA28E4FB22787139165EFBA91F90F8AA5814A503AD4EB04A8C7DD22CE2826"), org.bouncycastle.asn1.teletrust.a.a("04A8C7DD22CE28268B39B55416F0447C2FB77DE107DCD2A62E880EA53EEB62D57CB4390295DBC9943AB78696FA504C11"), bigIntegerA22, bigIntegerValueOf10);
                return new h(gVar6, org.bouncycastle.asn1.teletrust.a.b(gVar6, "041D1C64F068CF45FFA2A63A81B7C13F6B8847A3E77EF14FE3DB7FCAFE0CBD10E8E826E03436D646AAEF87B2E247D4AF1E8ABE1D7520F9C2A45CB1EB8E95CFD55262B70B29FEEC5864E19C054FF99129280E4646217791811142820341263C5315"), bigIntegerA22, bigIntegerValueOf10, null);
            case 8:
                BigInteger bigIntegerA23 = org.bouncycastle.asn1.teletrust.a.a("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B31F166E6CAC0425A7CF3AB6AF6B7FC3103B883202E9046565");
                BigInteger bigIntegerValueOf11 = BigInteger.valueOf(1L);
                g gVar7 = new g(org.bouncycastle.asn1.teletrust.a.a("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B412B1DA197FB71123ACD3A729901D1A71874700133107EC53"), org.bouncycastle.asn1.teletrust.a.a("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B412B1DA197FB71123ACD3A729901D1A71874700133107EC50"), org.bouncycastle.asn1.teletrust.a.a("7F519EADA7BDA81BD826DBA647910F8C4B9346ED8CCDC64E4B1ABD11756DCE1D2074AA263B88805CED70355A33B471EE"), bigIntegerA23, bigIntegerValueOf11);
                return new h(gVar7, org.bouncycastle.asn1.teletrust.a.b(gVar7, "0418DE98B02DB9A306F2AFCD7235F72A819B80AB12EBD653172476FECD462AABFFC4FF191B946A5F54D8D0AA2F418808CC25AB056962D30651A114AFD2755AD336747F93475B7A1FCA3B88F2B6A208CCFE469408584DC2B2912675BF5B9E582928"), bigIntegerA23, bigIntegerValueOf11, null);
            case 9:
                BigInteger bigIntegerA24 = org.bouncycastle.asn1.teletrust.a.a("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA70330870553E5C414CA92619418661197FAC10471DB1D381085DDADDB58796829CA90069");
                BigInteger bigIntegerValueOf12 = BigInteger.valueOf(1L);
                g gVar8 = new g(org.bouncycastle.asn1.teletrust.a.a("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA703308717D4D9B009BC66842AECDA12AE6A380E62881FF2F2D82C68528AA6056583A48F3"), org.bouncycastle.asn1.teletrust.a.a("7830A3318B603B89E2327145AC234CC594CBDD8D3DF91610A83441CAEA9863BC2DED5D5AA8253AA10A2EF1C98B9AC8B57F1117A72BF2C7B9E7C1AC4D77FC94CA"), org.bouncycastle.asn1.teletrust.a.a("3DF91610A83441CAEA9863BC2DED5D5AA8253AA10A2EF1C98B9AC8B57F1117A72BF2C7B9E7C1AC4D77FC94CADC083E67984050B75EBAE5DD2809BD638016F723"), bigIntegerA24, bigIntegerValueOf12);
                return new h(gVar8, org.bouncycastle.asn1.teletrust.a.b(gVar8, "0481AEE4BDD82ED9645A21322E9C4C6A9385ED9F70B5D916C1B43B62EEF4D0098EFF3B1F78E2D0D48D50D1687B93B97D5F7C6D5047406A5E688B352209BCB9F8227DDE385D566332ECC0EABFA9CF7822FDF209F70024A57B1AA000C55B881F8111B2DCDE494A5F485E5BCA4BD88A2763AED1CA2B2FA8F0540678CD1E0F3AD80892"), bigIntegerA24, bigIntegerValueOf12, null);
            case 10:
                BigInteger bigIntegerA25 = org.bouncycastle.asn1.teletrust.a.a("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA70330870553E5C414CA92619418661197FAC10471DB1D381085DDADDB58796829CA90069");
                BigInteger bigIntegerValueOf13 = BigInteger.valueOf(1L);
                g gVar9 = new g(org.bouncycastle.asn1.teletrust.a.a("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA703308717D4D9B009BC66842AECDA12AE6A380E62881FF2F2D82C68528AA6056583A48F3"), org.bouncycastle.asn1.teletrust.a.a("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA703308717D4D9B009BC66842AECDA12AE6A380E62881FF2F2D82C68528AA6056583A48F0"), org.bouncycastle.asn1.teletrust.a.a("7CBBBCF9441CFAB76E1890E46884EAE321F70C0BCB4981527897504BEC3E36A62BCDFA2304976540F6450085F2DAE145C22553B465763689180EA2571867423E"), bigIntegerA25, bigIntegerValueOf13);
                return new h(gVar9, org.bouncycastle.asn1.teletrust.a.b(gVar9, "04640ECE5C12788717B9C1BA06CBC2A6FEBA85842458C56DDE9DB1758D39C0313D82BA51735CDB3EA499AA77A7D6943A64F7A3F25FE26F06B51BAA2696FA9035DA5B534BD595F5AF0FA2C892376C84ACE1BB4E3019B71634C01131159CAE03CEE9D9932184BEEF216BD71DF2DADF86A627306ECFF96DBB8BACE198B61E00F8B332"), bigIntegerA25, bigIntegerValueOf13, null);
            case 11:
                BigInteger bigIntegerA26 = org.bouncycastle.asn1.teletrust.a.a("E95E4A5F737059DC60DF5991D45029409E60FC09");
                BigInteger bigIntegerValueOf14 = BigInteger.valueOf(1L);
                g gVar10 = new g(org.bouncycastle.asn1.teletrust.a.a("E95E4A5F737059DC60DFC7AD95B3D8139515620F"), org.bouncycastle.asn1.teletrust.a.a("340E7BE2A280EB74E2BE61BADA745D97E8F7C300"), org.bouncycastle.asn1.teletrust.a.a("1E589A8595423412134FAA2DBDEC95C8D8675E58"), bigIntegerA26, bigIntegerValueOf14);
                return new h(gVar10, org.bouncycastle.asn1.teletrust.a.b(gVar10, "04BED5AF16EA3F6A4F62938C4631EB5AF7BDBCDBC31667CB477A1A8EC338F94741669C976316DA6321"), bigIntegerA26, bigIntegerValueOf14, null);
            case 12:
                BigInteger bigIntegerA27 = org.bouncycastle.asn1.teletrust.a.a("E95E4A5F737059DC60DF5991D45029409E60FC09");
                BigInteger bigIntegerValueOf15 = BigInteger.valueOf(1L);
                g gVar11 = new g(org.bouncycastle.asn1.teletrust.a.a("E95E4A5F737059DC60DFC7AD95B3D8139515620F"), org.bouncycastle.asn1.teletrust.a.a("E95E4A5F737059DC60DFC7AD95B3D8139515620C"), org.bouncycastle.asn1.teletrust.a.a("7A556B6DAE535B7B51ED2C4D7DAA7A0B5C55F380"), bigIntegerA27, bigIntegerValueOf15);
                return new h(gVar11, org.bouncycastle.asn1.teletrust.a.b(gVar11, "04B199B13B9B34EFC1397E64BAEB05ACC265FF2378ADD6718B7C7C1961F0991B842443772152C9E0AD"), bigIntegerA27, bigIntegerValueOf15, null);
            case 13:
                BigInteger bigIntegerA28 = org.bouncycastle.asn1.teletrust.a.a("C302F41D932A36CDA7A3462F9E9E916B5BE8F1029AC4ACC1");
                BigInteger bigIntegerValueOf16 = BigInteger.valueOf(1L);
                g gVar12 = new g(org.bouncycastle.asn1.teletrust.a.a("C302F41D932A36CDA7A3463093D18DB78FCE476DE1A86297"), org.bouncycastle.asn1.teletrust.a.a("6A91174076B1E0E19C39C031FE8685C1CAE040E5C69A28EF"), org.bouncycastle.asn1.teletrust.a.a("469A28EF7C28CCA3DC721D044F4496BCCA7EF4146FBF25C9"), bigIntegerA28, bigIntegerValueOf16);
                return new h(gVar12, org.bouncycastle.asn1.teletrust.a.b(gVar12, "04C0A0647EAAB6A48753B033C56CB0F0900A2F5C4853375FD614B690866ABD5BB88B5F4828C1490002E6773FA2FA299B8F"), bigIntegerA28, bigIntegerValueOf16, null);
            case 14:
                BigInteger bigIntegerA29 = org.bouncycastle.asn1.teletrust.a.a("C302F41D932A36CDA7A3462F9E9E916B5BE8F1029AC4ACC1");
                BigInteger bigIntegerValueOf17 = BigInteger.valueOf(1L);
                g gVar13 = new g(org.bouncycastle.asn1.teletrust.a.a("C302F41D932A36CDA7A3463093D18DB78FCE476DE1A86297"), org.bouncycastle.asn1.teletrust.a.a("C302F41D932A36CDA7A3463093D18DB78FCE476DE1A86294"), org.bouncycastle.asn1.teletrust.a.a("13D56FFAEC78681E68F9DEB43B35BEC2FB68542E27897B79"), bigIntegerA29, bigIntegerValueOf17);
                return new h(gVar13, org.bouncycastle.asn1.teletrust.a.b(gVar13, "043AE9E58C82F63C30282E1FE7BBF43FA72C446AF6F4618129097E2C5667C2223A902AB5CA449D0084B7E5B3DE7CCC01C9"), bigIntegerA29, bigIntegerValueOf17, null);
            case 15:
                BigInteger bigIntegerA30 = org.bouncycastle.asn1.teletrust.a.a("D7C134AA264366862A18302575D0FB98D116BC4B6DDEBCA3A5A7939F");
                BigInteger bigIntegerValueOf18 = BigInteger.valueOf(1L);
                g gVar14 = new g(org.bouncycastle.asn1.teletrust.a.a("D7C134AA264366862A18302575D1D787B09F075797DA89F57EC8C0FF"), org.bouncycastle.asn1.teletrust.a.a("68A5E62CA9CE6C1C299803A6C1530B514E182AD8B0042A59CAD29F43"), org.bouncycastle.asn1.teletrust.a.a("2580F63CCFE44138870713B1A92369E33E2135D266DBB372386C400B"), bigIntegerA30, bigIntegerValueOf18);
                return new h(gVar14, org.bouncycastle.asn1.teletrust.a.b(gVar14, "040D9029AD2C7E5CF4340823B2A87DC68C9E4CE3174C1E6EFDEE12C07D58AA56F772C0726F24C6B89E4ECDAC24354B9E99CAA3F6D3761402CD"), bigIntegerA30, bigIntegerValueOf18, null);
            case 16:
                BigInteger bigIntegerA31 = org.bouncycastle.asn1.teletrust.a.a("D7C134AA264366862A18302575D0FB98D116BC4B6DDEBCA3A5A7939F");
                BigInteger bigIntegerValueOf19 = BigInteger.valueOf(1L);
                g gVar15 = new g(org.bouncycastle.asn1.teletrust.a.a("D7C134AA264366862A18302575D1D787B09F075797DA89F57EC8C0FF"), org.bouncycastle.asn1.teletrust.a.a("D7C134AA264366862A18302575D1D787B09F075797DA89F57EC8C0FC"), org.bouncycastle.asn1.teletrust.a.a("4B337D934104CD7BEF271BF60CED1ED20DA14C08B3BB64F18A60888D"), bigIntegerA31, bigIntegerValueOf19);
                return new h(gVar15, org.bouncycastle.asn1.teletrust.a.b(gVar15, "046AB1E344CE25FF3896424E7FFE14762ECB49F8928AC0C76029B4D5800374E9F5143E568CD23F3F4D7C0D4B1E41C8CC0D1C6ABD5F1A46DB4C"), bigIntegerA31, bigIntegerValueOf19, null);
            case 17:
                BigInteger bigIntegerA32 = org.bouncycastle.asn1.teletrust.a.a("A9FB57DBA1EEA9BC3E660A909D838D718C397AA3B561A6F7901E0E82974856A7");
                BigInteger bigIntegerValueOf20 = BigInteger.valueOf(1L);
                g gVar16 = new g(org.bouncycastle.asn1.teletrust.a.a("A9FB57DBA1EEA9BC3E660A909D838D726E3BF623D52620282013481D1F6E5377"), org.bouncycastle.asn1.teletrust.a.a("7D5A0975FC2C3057EEF67530417AFFE7FB8055C126DC5C6CE94A4B44F330B5D9"), org.bouncycastle.asn1.teletrust.a.a("26DC5C6CE94A4B44F330B5D9BBD77CBF958416295CF7E1CE6BCCDC18FF8C07B6"), bigIntegerA32, bigIntegerValueOf20);
                return new h(gVar16, org.bouncycastle.asn1.teletrust.a.b(gVar16, "048BD2AEB9CB7E57CB2C4B482FFC81B7AFB9DE27E1E3BD23C23A4453BD9ACE3262547EF835C3DAC4FD97F8461A14611DC9C27745132DED8E545C1D54C72F046997"), bigIntegerA32, bigIntegerValueOf20, null);
            case 18:
                BigInteger bigIntegerA33 = org.bouncycastle.asn1.teletrust.a.a("A9FB57DBA1EEA9BC3E660A909D838D718C397AA3B561A6F7901E0E82974856A7");
                BigInteger bigIntegerValueOf21 = BigInteger.valueOf(1L);
                g gVar17 = new g(org.bouncycastle.asn1.teletrust.a.a("A9FB57DBA1EEA9BC3E660A909D838D726E3BF623D52620282013481D1F6E5377"), org.bouncycastle.asn1.teletrust.a.a("A9FB57DBA1EEA9BC3E660A909D838D726E3BF623D52620282013481D1F6E5374"), org.bouncycastle.asn1.teletrust.a.a("662C61C430D84EA4FE66A7733D0B76B7BF93EBC4AF2F49256AE58101FEE92B04"), bigIntegerA33, bigIntegerValueOf21);
                return new h(gVar17, org.bouncycastle.asn1.teletrust.a.b(gVar17, "04A3E8EB3CC1CFE7B7732213B23A656149AFA142C47AAFBC2B79A191562E1305F42D996C823439C56D7F7B22E14644417E69BCB6DE39D027001DABE8F35B25C9BE"), bigIntegerA33, bigIntegerValueOf21, null);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                BigInteger bigIntegerA34 = org.bouncycastle.asn1.teletrust.a.a("D35E472036BC4FB7E13C785ED201E065F98FCFA5B68F12A32D482EC7EE8658E98691555B44C59311");
                BigInteger bigIntegerValueOf22 = BigInteger.valueOf(1L);
                g gVar18 = new g(org.bouncycastle.asn1.teletrust.a.a("D35E472036BC4FB7E13C785ED201E065F98FCFA6F6F40DEF4F92B9EC7893EC28FCD412B1F1B32E27"), org.bouncycastle.asn1.teletrust.a.a("3EE30B568FBAB0F883CCEBD46D3F3BB8A2A73513F5EB79DA66190EB085FFA9F492F375A97D860EB4"), org.bouncycastle.asn1.teletrust.a.a("520883949DFDBC42D3AD198640688A6FE13F41349554B49ACC31DCCD884539816F5EB4AC8FB1F1A6"), bigIntegerA34, bigIntegerValueOf22);
                return new h(gVar18, org.bouncycastle.asn1.teletrust.a.b(gVar18, "0443BD7E9AFB53D8B85289BCC48EE5BFE6F20137D10A087EB6E7871E2A10A599C710AF8D0D39E2061114FDD05545EC1CC8AB4093247F77275E0743FFED117182EAA9C77877AAAC6AC7D35245D1692E8EE1"), bigIntegerA34, bigIntegerValueOf22, null);
            case 20:
                BigInteger bigIntegerA35 = e.a("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                BigInteger bigIntegerValueOf23 = BigInteger.valueOf(2L);
                f fVar = new f(163, 1, 2, 8, e.a("07A526C63D3E25A256A007699F5447E32AE456B50E"), e.a("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), bigIntegerA35, bigIntegerValueOf23);
                return new h(fVar, e.b(fVar, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), bigIntegerA35, bigIntegerValueOf23, null);
            case 21:
                BigInteger bigIntegerA36 = e.a("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                BigInteger bigIntegerValueOf24 = BigInteger.valueOf(65390L);
                f fVar2 = new f(176, 1, 2, 43, e.a("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), e.a("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), bigIntegerA36, bigIntegerValueOf24);
                return new h(fVar2, e.b(fVar2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), bigIntegerA36, bigIntegerValueOf24, null);
            case 22:
                BigInteger bigIntegerA37 = e.a("40000000000000000000000004A20E90C39067C893BBB9A5");
                BigInteger bigIntegerValueOf25 = BigInteger.valueOf(2L);
                f fVar3 = new f(191, 9, e.a("2866537B676752636A68F56554E12640276B649EF7526267"), e.a("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), bigIntegerA37, bigIntegerValueOf25);
                return new h(fVar3, e.b(fVar3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), bigIntegerA37, bigIntegerValueOf25, org.bouncycastle.util.encoders.a.c("4E13CA542744D696E67687561517552F279A8C84"));
            case 23:
                BigInteger bigIntegerA38 = e.a("20000000000000000000000050508CB89F652824E06B8173");
                BigInteger bigIntegerValueOf26 = BigInteger.valueOf(4L);
                f fVar4 = new f(191, 9, e.a("401028774D7777C7B7666D1366EA432071274F89FF01E718"), e.a("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), bigIntegerA38, bigIntegerValueOf26);
                return new h(fVar4, e.b(fVar4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), bigIntegerA38, bigIntegerValueOf26, null);
            case 24:
                BigInteger bigIntegerA39 = e.a("155555555555555555555555610C0B196812BFB6288A3EA3");
                BigInteger bigIntegerValueOf27 = BigInteger.valueOf(6L);
                f fVar5 = new f(191, 9, e.a("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), e.a("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), bigIntegerA39, bigIntegerValueOf27);
                return new h(fVar5, e.b(fVar5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), bigIntegerA39, bigIntegerValueOf27, null);
            case 25:
                BigInteger bigIntegerA40 = e.a("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                BigInteger bigIntegerValueOf28 = BigInteger.valueOf(65096L);
                f fVar6 = new f(208, 1, 2, 83, BigInteger.valueOf(0L), e.a("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), bigIntegerA40, bigIntegerValueOf28);
                return new h(fVar6, e.b(fVar6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), bigIntegerA40, bigIntegerValueOf28, null);
            case 26:
                BigInteger bigIntegerA41 = e.a("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                BigInteger bigIntegerValueOf29 = BigInteger.valueOf(4L);
                f fVar7 = new f(239, 36, e.a("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), e.a("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), bigIntegerA41, bigIntegerValueOf29);
                return new h(fVar7, e.b(fVar7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), bigIntegerA41, bigIntegerValueOf29, null);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                BigInteger bigIntegerA42 = e.a("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                BigInteger bigIntegerValueOf30 = BigInteger.valueOf(6L);
                f fVar8 = new f(239, 36, e.a("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), e.a("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), bigIntegerA42, bigIntegerValueOf30);
                return new h(fVar8, e.b(fVar8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), bigIntegerA42, bigIntegerValueOf30, null);
            case 28:
                BigInteger bigIntegerA43 = e.a("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                BigInteger bigIntegerValueOf31 = BigInteger.valueOf(10L);
                f fVar9 = new f(239, 36, e.a("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), e.a("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), bigIntegerA43, bigIntegerValueOf31);
                return new h(fVar9, e.b(fVar9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), bigIntegerA43, bigIntegerValueOf31, null);
            default:
                BigInteger bigIntegerA44 = e.a("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                BigInteger bigIntegerValueOf32 = BigInteger.valueOf(65286L);
                f fVar10 = new f(272, 1, 3, 56, e.a("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), e.a("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), bigIntegerA44, bigIntegerValueOf32);
                return new h(fVar10, e.b(fVar10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), bigIntegerA44, bigIntegerValueOf32, null);
        }
    }
}
