package kr.mymedi.consultation.api

import kr.mymedi.consultation.api.request.ConsultationCompleteRequest
import kr.mymedi.consultation.api.request.ConsultationCreateRequest
import kr.mymedi.consultation.api.response.ConsultationResponse
import kr.mymedi.consultation.application.dto.ConsultationCreateDto
import kr.mymedi.consultation.application.port.inbound.CreateConsultationUseCase
import kr.mymedi.consultation.application.port.inbound.GetConsultationUseCase
import kr.mymedi.consultation.application.port.inbound.UpdateConsultationUseCase
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/consultations")
class ConsultationController(
    private val createConsultationUseCase: CreateConsultationUseCase,
    private val getConsultationUseCase: GetConsultationUseCase,
    private val updateConsultationUseCase: UpdateConsultationUseCase,
) {
    @GetMapping("/{id}")
    fun getConsultation(
        @PathVariable id: Long,
    ): ResponseEntity<ConsultationResponse> {
        val dto = getConsultationUseCase.getConsultation(id)
        return ResponseEntity.ok(ConsultationResponse.from(dto))
    }

    @GetMapping
    fun getConsultationsByUserId(
        @RequestParam userId: Long,
    ): ResponseEntity<List<ConsultationResponse>> {
        val dtos = getConsultationUseCase.getConsultationsByUserId(userId)
        return ResponseEntity.ok(dtos.map { ConsultationResponse.from(it) })
    }

    @PostMapping
    fun createConsultation(
        @RequestBody request: ConsultationCreateRequest,
    ): ResponseEntity<ConsultationResponse> {
        val dto =
            createConsultationUseCase.createConsultation(
                ConsultationCreateDto(
                    userId = request.userId,
                    doctorId = request.doctorId,
                    symptom = request.symptom,
                    consultationFee = request.consultationFee,
                    scheduledAt = request.scheduledAt,
                ),
            )
        return ResponseEntity.status(HttpStatus.CREATED).body(ConsultationResponse.from(dto))
    }

    @PutMapping("/{id}/start")
    fun startConsultation(
        @PathVariable id: Long,
    ): ResponseEntity<ConsultationResponse> {
        val dto = updateConsultationUseCase.startConsultation(id)
        return ResponseEntity.ok(ConsultationResponse.from(dto))
    }

    @PutMapping("/{id}/complete")
    fun completeConsultation(
        @PathVariable id: Long,
        @RequestBody request: ConsultationCompleteRequest,
    ): ResponseEntity<ConsultationResponse> {
        val dto = updateConsultationUseCase.completeConsultation(id, request.prescription)
        return ResponseEntity.ok(ConsultationResponse.from(dto))
    }

    @PutMapping("/{id}/cancel")
    fun cancelConsultation(
        @PathVariable id: Long,
    ): ResponseEntity<ConsultationResponse> {
        val dto = updateConsultationUseCase.cancelConsultation(id)
        return ResponseEntity.ok(ConsultationResponse.from(dto))
    }
}
