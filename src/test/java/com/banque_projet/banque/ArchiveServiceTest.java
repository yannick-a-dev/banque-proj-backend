package com.banque_projet.banque;

import com.banque_projet.banque.domain.ArchiveRecord;
import com.banque_projet.banque.repository.ArchiveRepository;
import com.banque_projet.banque.service.ArchiveService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class ArchiveServiceTest {

    @Mock
    private ArchiveRepository archiveRepository;

    @InjectMocks
    private ArchiveService archiveService;

    @Test
    void shouldSaveArchiveRecord() {
        ArchiveRecord record = ArchiveRecord.builder()
                .recordId("PAYMENT")
                .content("test-content")
                .archivedAt(LocalDateTime.now())
                .build();

        when(archiveRepository.save(any())).thenReturn(record);

        ArchiveRecord saved = archiveService.saveArchive(record);

        assertThat(saved).isNotNull();
        verify(archiveRepository).save(record);
    }
}
