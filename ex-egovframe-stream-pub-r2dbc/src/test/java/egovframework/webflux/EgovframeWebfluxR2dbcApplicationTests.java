package egovframework.webflux;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import egovframework.webflux.entity.Sample;
import egovframework.webflux.repository.IdsRepository;
import egovframework.webflux.repository.SampleRepository;
import reactor.test.StepVerifier;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EgovframeWebfluxR2dbcApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void readsSeededSamplesAndSequence(@Autowired SampleRepository samples, @Autowired IdsRepository ids) {
        StepVerifier.create(samples.findBySampleIdContaining("SAMPLE-", Sort.by("sampleId").descending())
                .map(Sample::getSampleId).collectList().zipWith(ids.findByTableName("sample")))
                .expectNextMatches(result -> !result.getT1().isEmpty()
                        && result.getT1().size() == result.getT2().getSeq()
                        && result.getT1().get(0).equals("SAMPLE-%05d".formatted(result.getT2().getSeq())))
                .verifyComplete();
    }

}
