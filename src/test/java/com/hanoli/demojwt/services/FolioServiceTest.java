package com.hanoli.demojwt.services;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.hanoli.demojwt.entity.Cliente;
import com.hanoli.demojwt.entity.Folio;
import com.hanoli.demojwt.repository.ClienteRepository;
import com.hanoli.demojwt.repository.FolioRepository;
import com.hanoli.shessmat.dto.FolioRequestDTO;

class FolioServiceTest {

    @Test
    void actualizarFolioInvalidatesExistingTicket() {
        FolioRepository folioRepository = mock(FolioRepository.class);
        ClienteRepository clienteRepository = mock(ClienteRepository.class);
        FolioService service = new FolioService();
        service.folioRepository = folioRepository;
        service.clienteRepository = clienteRepository;

        Folio folio = new Folio();
        folio.setRutaTicket("tickets/2026/12/F2026-1.pdf");
        folio.setFechaTicket(LocalDateTime.now());
        Cliente cliente = new Cliente();
        FolioRequestDTO dto = new FolioRequestDTO();
        dto.setClienteId(1L);

        when(folioRepository.findById(1L)).thenReturn(Optional.of(folio));
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(folioRepository.save(folio)).thenReturn(folio);

        service.actualizarFolio(1L, dto);

        assertNull(folio.getRutaTicket());
        assertNull(folio.getFechaTicket());
        verify(folioRepository).save(folio);
    }
}
